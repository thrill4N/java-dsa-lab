# Java DSA Lab

[![CI](https://github.com/thrill4N/java-dsa-lab/actions/workflows/ci.yml/badge.svg)](https://github.com/thrill4N/java-dsa-lab/actions/workflows/ci.yml)

An educational Java project for implementing and testing data structures and algorithms. The current implementation is a generic singly linked list; additional structures are planned, not yet available.

These implementations are for learning. Prefer JDK collections such as `ArrayList` or `ArrayDeque` in production code.

## Status

| Structure | Status | Documentation |
|---|---|---|
| Singly linked list | Done | [Complexity](docs/complexity.md), [design decisions](docs/design-decisions.md) |
| Stack and queue | Planned | [Roadmap](docs/PROPOSED-CHANGES.md) |
| Searching and sorting | Planned | [Roadmap](docs/PROPOSED-CHANGES.md) |
| Hash table, heap, trees, and graph | Planned | [Roadmap](docs/PROPOSED-CHANGES.md) |

## Build and test

Install JDK 21. Maven is not required; the checked-in wrapper downloads the pinned Maven distribution.

```sh
./mvnw verify
./mvnw test
```

On Windows, run:

```powershell
.\mvnw.cmd verify
```

## Package map

| Package | Contents |
|---|---|
| `io.github.thrill4n.dsa.linear` | Singly linked list |

## Project notes

- [Complexity and JDK alternatives](docs/complexity.md)
- [Design decisions](docs/design-decisions.md)
- [Known problems and how Phase 1 addresses them](docs/PROBLEMS.md)
- [Proposed changes and roadmap](docs/PROPOSED-CHANGES.md)
- [Phase 1 requirements](PRD.md)

The list is a learning exercise and does not replace the JDK's production collections.

## License

Distributed under the [MIT License](LICENSE).
