# Data Structures and Algorithms in Java

[![CI](https://github.com/thrill4N/Data-structures-and-algorithms-/actions/workflows/ci.yml/badge.svg)](https://github.com/thrill4N/Data-structures-and-algorithms-/actions/workflows/ci.yml)

Clear, tested Java implementations of selected data structures and
algorithms, with documented contracts and complexity. The goal is a small,
coherent body of work that shows algorithmic understanding and sound
engineering habits, not the largest possible feature count.

> **These are educational implementations.** For production code, prefer the
> JDK collections (`ArrayList`, `ArrayDeque`, `HashMap`, `PriorityQueue`,
> `TreeMap`). Each implementation documents when and why.

## Status

Only the items marked **Done** exist and are tested. Everything else is
planned; see [docs/PROPOSED-CHANGES.md](docs/PROPOSED-CHANGES.md) for the
roadmap.

| Topic | Status | Where |
|---|---|---|
| Singly linked list (append, filter, min, max, iteration) | **Done** | [`SinglyLinkedList`](src/main/java/io/github/thrill4n/dsa/linear/SinglyLinkedList.java) |
| Stack and queue | Planned | |
| Binary search and sorting | Planned | |
| Hash table | Planned | |
| Binary heap / priority queue | Planned | |
| Binary search tree | Planned | |
| Graph, BFS, DFS, shortest path | Planned | |
| Ticket-workflow demonstration | Planned | |

## Build and test

Prerequisite: **JDK 21**. Maven is downloaded automatically by the wrapper.

```bash
./mvnw verify          # compile (warnings are errors) and run all tests
./mvnw test            # tests only
```

On Windows use `mvnw.cmd verify`.

### With Docker

The repository is a library, so the image is a reproducible build-and-test
environment rather than a service.

```bash
docker build -t java-dsa-lab .      # builds and runs ./mvnw verify inside the image
docker run --rm java-dsa-lab        # re-runs the tests offline

# export the jar without running anything
docker build --target artifact --output type=local,dest=dist .
```

## Using the linked list

```java
SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
list.append(1); list.append(2); list.append(5); list.append(4);
list.append(6); list.append(3); list.append(7); list.append(9);

list.getFiltered(4);   // [5, 6, 7, 9]  (strictly greater than 4)
list.getMax();         // Optional[9]
list.getMin();         // Optional[1]
```

| Method | Behaviour |
|---|---|
| `append(e)` | Adds to the end in O(1). `null` throws `NullPointerException`. |
| `getFiltered(t)` | New list of elements strictly greater than `t`, in order. |
| `getMax()` / `getMin()` | `Optional`; empty for an empty list; first occurrence on ties. |
| `size()` / `isEmpty()` | O(1). |
| `iterator()` | In-order; `remove()` unsupported. |

Full contracts and complexity: [docs/complexity.md](docs/complexity.md).

## Project layout

```text
src/main/java/io/github/thrill4n/dsa/linear/   implementations
src/test/java/io/github/thrill4n/dsa/linear/   JUnit 5 tests
docs/                                          complexity, design decisions, planning
.github/workflows/ci.yml                       build + test, plus Docker build
Dockerfile                                     hermetic build and test image
```

## Documentation

- [Complexity and tradeoffs](docs/complexity.md)
- [Design decisions](docs/design-decisions.md)
- [Roadmap](docs/PROPOSED-CHANGES.md)
- [Assessment of the original codebase](docs/PROBLEMS.md): a snapshot of the
  starting point, written before Phase 1 fixed most of what it lists
- [Phase 1 PRD](docs/planning/PRD.md) and
  [implementation plan](docs/planning/IMPLEMENTATION-PLAN.md)

## License

MIT, see [LICENSE](LICENSE).
