---
trigger: always_on
---
# Java Rules

- Use Java 25 (`pom.xml` sets the release to `25`).
- Run tests with `scripts/test.sh`; Java is not installed on the host.
- Follow TDD: write a failing test first, then make the minimal change to pass it.
- Keep tests deterministic. Do not rely on randomness (`ReversiPlay.java` uses `Random`); arrange board states directly with `setMasuStsForcibly` from `src/jp/gr/java_conf/yuta_yoshinaga/reversi4color/model/Reversi.java`.
- Compare expected values with `assertEquals`.
- Preserve existing line endings (the repository mixes CRLF and LF) and tab indentation.
- Remove confirmed dead code.
