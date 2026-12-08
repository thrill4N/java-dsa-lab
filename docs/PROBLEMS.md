# Problems addressed by Phase 1

This concise summary is derived from [issue #1](https://github.com/thrill4N/java-dsa-lab/issues/1) and `PRD.md`. The original `PROBLEMS.md` referenced by the issue was not present in the checkout or Git history, so this is not a verbatim copy.

| Finding | Impact | Phase 1 response |
|---|---|---|
| Scope and project identity were unclear | Reviewers could not tell what was implemented or planned | README states the current scope and marks future work as planned |
| No build system or conventional source layout | A fresh checkout had no repeatable build | Maven, JDK 21, Wrapper, and standard `src` layout |
| No automated tests | Regressions did not fail a build | JUnit 5 tests run by Maven and CI |
| List behavior was undocumented | Null handling, filtering, and empty extrema were implicit | Public Javadocs and a complexity reference |
| `Numbers` inherited from the list | The type relationship was invalid and mutable | Removed `Numbers`; tests use standard and custom comparable values |
| Append traversed the list | Repeated construction took quadratic time | `tail` and `size` maintain O(1) append |
| README did not match the implementation | It named `getFilter` and claimed unsupported filtering | Rewritten README documents `getFiltered` and only implemented behavior |
| Generated and IDE files were tracked | Repository contents included BlueJ and compiled artifacts | Removed artifacts and added ignore/editor settings |
| No CI gate existed | Changes were not automatically built and tested | Pinned GitHub Actions workflow for Maven verification |
| Learning objectives were not visible | The repository did not explain its design choices | Complexity guide and design decision record |
