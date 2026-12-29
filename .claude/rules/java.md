---
globs: ["**/*.java"]
---
# Java Development Rules

- Use Java 8 syntax and APIs only.
- Run tests with `scripts/test.sh`; Java and Maven run through Docker.
- Add a failing test first, then make the smallest change that passes.
- Keep tests deterministic. CPU moves use `Random`; `ReversiPlay.setR` can replace it.
- Compare expected values with `assertEquals`.
- Preserve existing line endings. The repository uses both CRLF and LF.
- Aim for at least 80% line coverage for each changed model class. Do not lower the target.
- Remove confirmed dead code when you encounter it.
