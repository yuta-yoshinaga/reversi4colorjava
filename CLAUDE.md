# Reversi 4 Color Java

## Overview

This repository is a Java 25 web app for four-color Reversi, built with Maven and Servlets. The browser sends requests to `POST /FrontController`. The response is JSON containing a list of callbacks for the browser.

## Requirements

- Docker, `jq`, and Python 3 are required on the host.
- Java and Maven are not required on the host. Maven runs in Docker.
- The first Maven run downloads dependencies and can take time. Maven dependencies are stored in `~/.cache/reversi4colorjava` by default. `XDG_CACHE_HOME` can change the cache root.

## Commands

```sh
scripts/test.sh [Class | Class#method]
scripts/mvn.sh <args>                # for example: scripts/mvn.sh clean verify
scripts/shared-hooks.sh sync <sha>   # copy the shared hooks from repo-standards
scripts/shared-hooks.sh check        # compare with scripts/shared-hooks.conf
scripts/shared-page.sh sync <tag>    # copy a reversigo shared page release
scripts/shared-page.sh check         # compare with scripts/shared-page.version
scripts/hooks-test.sh                # after editing .claude/ or .agents/
scripts/smoke-image.sh <image>       # check that a built image serves a game
scripts/browser-test.sh <image>      # run reversigo's live browser test (clone reversigo first)
scripts/verify-deploy.sh <url> <sha> # wait for the matching production deploy
scripts/check.sh                     # Java and hook tests in parallel
```

`scripts/test.sh` runs all tests when given no argument.

## Architecture

- `src/jp/gr/java_conf/yuta_yoshinaga/reversi4color/model/` contains game rules, play control, settings, and JSON callback data. `Reversi.java` holds the board, and `ReversiPlay.java` controls a game.
- `src/jp/gr/java_conf/yuta_yoshinaga/reversi4color/controller/FrontController.java` is the servlet for `POST /FrontController`. Its `func` parameter can be `setSetting`, `resume`, `reset`, `reversiPlay`, `redraw`, or `undo`. Invalid settings return 400; `reset`, `reversiPlay`, `redraw`, and `undo` return 409 when no game is available on the server.
- The colors are black, white, blue, and red (`REVERSI_STS_*` in `ReversiConst.java`).
- Turns go from colors 1 to 2 to 3 to 4, skipping colors that cannot move. In a game against the CPU, CPUs move until it is the player's turn.
- The game is stored in the server HTTP session as a `ReversiPlay` value under the key `rvPlay`. Active games are also saved in the `reversi-game` cookie and restored after a restart by replaying their moves. Ended games are removed from the cookie. When changing the cookie format, increment its version and keep reading the previous format. Browser settings are kept in Web Storage and sent with `setSetting`.
- `FrontController` implements `ReversiPlayInterface`. `ReversiPlay` calls it through `ReversiPlayDelegate` to collect callback data.
- EASY and NOR CPU moves use rules; FAIR and HARD CPU moves use ReversiSearch playouts. ReversiSearch uses a fixed number of tries regardless of board size to keep response times bounded. When changing CPU strength, pass the ordering test in `ReversiSearchTest`: each level must win more than 25% against three CPUs one level below. `ReversiPlay.setR` can replace the random source for a test.
- The page is a copy of reversigo in `WebContent/` and starts with `players: 4`. To change the page, update reversigo and run `scripts/shared-page.sh sync <tag>`.
- Render runs the root `Dockerfile` in the service `reversi4colorjava`, deployed from `master`. There is no development site, so try a change in the local image before a release: `docker run --rm -p 8080:8080 reversi4colorjava`. Active games are restored from the `reversi-game` cookie after deployments and free-plan sleeps. When changing `Dockerfile`, run `docker build -t reversi4colorjava .` and `scripts/smoke-image.sh reversi4colorjava`.
- `GET /version` returns `RENDER_GIT_COMMIT` (or `unknown`) without a session. `.github/workflows/verify-deploy.yml` checks production after master pushes and daily; `scripts/verify-deploy.sh` accepts an older deployment when the Render Build Filter files are unchanged. The image CI job also runs `scripts/browser-test.sh` using reversigo’s pinned `e2e/live.js`.
- The Render service has these Build Filters: `Dockerfile`, `.dockerignore`, `pom.xml`, `src/**`, and `WebContent/**`. A push that changes none of these does not deploy, and Render reports no error. `render services update` removes Build Filters not named in the command, so always pass `--health-check-path /` and every `--build-filter-path`, and compare the settings before and after. When the image starts to use another file, add its path to the service and to this list.

## Testing

- Tests are in `src/jp/gr/java_conf/yuta_yoshinaga/reversi4color/test/`, in the `jp.gr.java_conf.yuta_yoshinaga.reversi4color.test` package.
- `pom.xml` excludes that package from main compilation and includes it for test compilation. Surefire fails the build when it finds no tests.
- Put new test classes in the same package and end their names with `Test.java`.
- Use Java 25 syntax and APIs.
- Many existing tests use `flag = false; if (cond) flag = true; assertTrue(flag);`. A false condition still fails, but the failure does not show expected and actual values. New tests should compare values with `assertEquals`.
- `testReversiPlayCpu`, `testReset`, and `testGetNextCol` in `ReversiPlayTest.java` set `flag = true` and then assert it. They fail only when the call throws, but they still count toward coverage. Do not rely on them as a check of behavior.
- Keep tests deterministic. Use `ReversiPlay.setR` when a test needs a fixed random source.
- `ReversiPlayGameTest` checks complete games against an independent implementation of the rules.
- Aim for at least 80% line coverage for each model class changed. Do not lower the target. `ReversiConst` holds only constants, so `coverage-gate` always reports 0% for it and exits 1 when it changes; check that every other class passes.

## File care

- Line endings are mixed. `FrontController.java`, `ReversiPlay.java`, `ReversiConst.java`, `ReversiSetting.java`, `ReversiPlayTest.java`, `ReversiPointTest.java`, `ReversiHistoryTest.java`, `ReversiTest.java`, `CallbacksJsonTest.java`, `FuncsJsonTest.java`, and `ResJsonTest.java` use CRLF. Preserve the existing endings in each file.
- `.github/workflows/api-docs.yml` generates API documentation from `Doxygen/Doxyfile.doxy` and publishes it to https://yuta-yoshinaga.github.io/reversi4colorjava/ on every push to `develop`. Pull requests only check that the documentation can be generated. Missing class, member, parameter, or return descriptions make generation fail. Do not commit generated `Doxygen/html/` files. Keep only README images in `docs/`.
- `WebContent/{js,css,images,fonts}`, `manifest.json`, and `index.html` are copies of reversigo. Do not edit them by hand; use `scripts/shared-page.sh sync <tag>`.
- The files listed in `.claude/hooks/shared-hooks.manifest` are copies of repo-standards, and CI fails when one differs. Do not edit them by hand. Fix them in repo-standards, then run `scripts/shared-hooks.sh sync <sha>` with a commit on its `main` branch. Keep Java-specific checks in `java-commit-gate.sh`.

## Git workflow

- Renovate opens pull requests against `develop` every Monday from 00:00 to 09:00 Asia/Tokyo, waits 7 days after release, and never automerges. Major `com.heroku:webapp-runner` updates are disabled because Tomcat 11 also needs `jakarta.servlet-api` 6.1. Updates to `jakarta.servlet:jakarta.servlet-api` are limited to versions below 6.1 because Tomcat 10.1 implements Servlet 6.0. Re-enable an update when its related change is ready. Only JDK versions with long-term support (25, 29, 33, and so on) are offered, in one pull request for every build file; update the JDK number in the documents by hand. It also tracks Doxygen; write the new `DOXYGEN_SHA256` in `.github/workflows/api-docs.yml` by hand, or Build API Docs fails. Updates to `.github/workflows/release-tag.yml` are grouped separately because pull request checks cannot verify them.
- `develop` is the default branch and the pull request target.
- The commit hook runs tests once when Java files or `pom.xml` are staged and `git commit` is run by itself. It tests only the staged index and does not report unstaged Java changes. When Java or `pom.xml` changes exist, it refuses a commit joined with commands that may change files, such as `git add`. Run `git add` first, then run `git commit` by itself.
- `dele-receipt` checks Go and frontend code only. Use `scripts/check.sh` for Java changes.
- A push to `develop` publishes the API documentation and deploys no site. A push to `master` that changes the site deploys production; every push to `master` creates a version tag and GitHub release. Pushes, pull request creation, and merges need the user's explicit instruction in the current session.

## Commit message format

Use Conventional Commits: `<type>[optional scope]: <description>`. Use a short, lowercase, imperative description without a period. Common types include `feat`, `fix`, `docs`, `refactor`, `test`, and `chore`.

## Core principles

- Keep changes focused and find the cause of a bug.
- Add or update unit tests with implementation changes.
- Make tests deterministic and compare expected values directly.

## Skill routing

- Coverage work: `coverage-gate` skill.
- Preparing or landing a pull request: `land-pr` skill.
- Proving a test catches a regression: `mutation-proof` skill.
- Reviewing tests for assertions that do not check behavior: `vacuous-test-hunter` agent.
- Java-specific rules: `.claude/rules/java.md`.
