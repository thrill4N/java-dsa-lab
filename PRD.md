# PRD: Phase 1 — Foundation and Quality Gate

| | |
|---|---|
| **Project** | `java-dsa-lab` (proposed new name for `Data-structures-and-algorithms-`) |
| **Owner** | Nkululeko |
| **Status** | Draft, awaiting go-ahead |
| **Scope** | Phases 1 and 2 of `docs/PROPOSED-CHANGES.md`: buildable, tested, documented, CI-verified linked list |
| **Inputs** | `docs/PROBLEMS.md`, `docs/PROPOSED-CHANGES.md`, the current repository at HEAD |

---

## 1. Summary

The repository holds one singly linked list exercise with a print-only test driver, no build tool, no contracts, no CI, and committed build artifacts. Its name promises a DSA collection it does not yet contain.

Phase 1 does not add data structures. It builds the engineering floor that every later structure will stand on: a conventional Maven project, an automated test suite, explicit API contracts, a corrected linked list, accurate documentation, a clean repository, and a CI gate. Without this, Phases 3–5 would multiply the existing problems.

## 2. Problem statement

A reviewer who opens the repo today cannot tell what it is, cannot build it with one documented command, cannot trust it (nothing fails when behaviour breaks), and sees code whose behaviour is only discoverable by reading the implementation. The linked list itself has a performance defect (O(n²) construction) and a misleading type design (`Numbers extends MyLinkedList<Numbers>`).

The audience that matters is a technical reviewer deciding in a few minutes whether the author has sound engineering judgment. The current state answers that question poorly even though the underlying exercise is fine.

## 3. Goals

- **G1.** A fresh clone builds and passes all tests with one documented command, using only a JDK.
- **G2.** Every public method of the list has a written contract and automated tests that enforce it.
- **G3.** A regression or deliberately broken test turns CI red on push and on pull request.
- **G4.** The list is correct and efficient by design: O(1) append, no misleading inheritance, no leaked internals.
- **G5.** The repository communicates honestly what exists and what is planned.
- **G6.** The structure, conventions, and decision records set a pattern that Phases 3–5 can copy without rework.

## 4. Non-goals

- New data structures or algorithms (Phases 3–4).
- The ticket-workflow demo (Phase 5).
- Benchmarks, coverage thresholds, formatters, or static-analysis gates. They are deferred until the basic pipeline has proven reliable, as `PROPOSED-CHANGES.md` advises.
- A fail-fast iterator, thread safety, `equals`/`hashCode`, or removal operations on the list.
- Publishing to Maven Central.
- Renaming the GitHub repository. That is a manual action by the owner (see OD-1).

## 5. Users

| Persona | Needs |
|---|---|
| **Reviewer** (recruiter, interviewer, peer) | Understand purpose in under a minute; see tests and green CI; judge design reasoning |
| **Author** | Add a new structure by copying a clear pattern; trust tests to catch mistakes |
| **Future contributor** | Build and test with documented commands; learn the conventions without asking |

## 6. Functional requirements

Priorities: **P0** must ship, **P1** should ship, **P2** nice to have.

### Build and layout

| ID | Requirement | Pri |
|---|---|---|
| FR-1 | Maven project with a single pinned Java LTS release (default 21), UTF-8 sources, `maven.compiler.release` set, standard `src/main/java` and `src/test/java` layout. | P0 |
| FR-2 | Code lives under base package `io.github.thrill4n.dsa`, with the list in `...dsa.linear`. | P0 |
| FR-3 | Maven Wrapper committed so only a JDK is required. | P1 |
| FR-4 | Compiler warnings enabled (`-Xlint:all`); build fails on warnings unless that proves unworkable. | P1 |

### Linked list correctness and API

| ID | Requirement | Pri |
|---|---|---|
| FR-5 | `append` is O(1) via a `tail` reference; the list tracks `size`. | P0 |
| FR-6 | `Node` is a private static nested class; no internals are visible outside the list. | P0 |
| FR-7 | `Numbers` no longer extends the list (default: remove it and use `Integer`; see OD-3). | P0 |
| FR-8 | Contracts defined and implemented as specified in section 7. | P0 |
| FR-9 | `size()`, `isEmpty()`, and `Iterable<E>` support, so behaviour is observable without relying on `toString`. | P1 |

### Tests

| ID | Requirement | Pri |
|---|---|---|
| FR-10 | JUnit 5 suite replaces `TestApplication`; no `main`-based drivers remain. | P0 |
| FR-11 | Characterization tests are committed first and pin the pre-refactor behaviour, so every later behaviour change is a visible, deliberate diff. | P1 |
| FR-12 | Coverage of the matrix in section 8, including a deterministic randomized test against an `ArrayList` oracle and a package-private invariant check. | P0 |

### CI

| ID | Requirement | Pri |
|---|---|---|
| FR-13 | GitHub Actions workflow runs the same command as local development on every push and pull request. | P0 |
| FR-14 | Workflow uses least-privilege permissions (`contents: read`), pinned action references, dependency caching, and cancels superseded runs. | P0 |
| FR-15 | Dependabot configured for GitHub Actions and Maven updates. | P2 |

### Documentation and hygiene

| ID | Requirement | Pri |
|---|---|---|
| FR-16 | README replaced: purpose, scope, honest status table, prerequisites, exact build/test commands, package map, CI badge, note that custom structures are educational. | P0 |
| FR-17 | `docs/complexity.md` (list operations, space, JDK alternatives) and `docs/design-decisions.md` (decisions and alternatives, including everything in section 10). | P0 |
| FR-18 | `docs/PROBLEMS.md` and `docs/PROPOSED-CHANGES.md` committed as the project's planning record. | P1 |
| FR-19 | Remove all `.class`, `.ctxt`, `package.bluej`, `project 1.zip`, and `README.TXT`; add `.gitignore`, `.gitattributes`, `.editorconfig`. | P0 |
| FR-20 | Original files are moved with `git mv` where they survive, so history follows the code. | P1 |

## 7. API contract (normative)

Class: `SinglyLinkedList<E extends Comparable<? super E>>`. Not thread-safe. Null elements are not permitted.

| Method | Contract | Time | Extra space |
|---|---|---|---|
| `void append(E e)` | Adds `e` at the end. `e == null` → `NullPointerException`. | O(1) | O(1) |
| `int size()` | Number of elements. | O(1) | O(1) |
| `boolean isEmpty()` | `size() == 0`. | O(1) | O(1) |
| `SinglyLinkedList<E> getFiltered(E threshold)` | New list of elements `x` with `x.compareTo(threshold) > 0`, in original order. Never `null`. Does not modify the receiver. Elements are shared by reference, nodes are not. `threshold == null` → `NullPointerException`. | O(n) | O(k) for k results |
| `Optional<E> getMax()` | Largest element by `compareTo`; `Optional.empty()` if the list is empty. On ties the first occurrence is returned. | O(n) | O(1) |
| `Optional<E> getMin()` | Smallest element, same rules. | O(n) | O(1) |
| `Iterator<E> iterator()` | In-order iteration. `remove()` is unsupported. Not fail-fast: behaviour after concurrent structural modification is unspecified. | O(1) per step | O(1) |
| `String toString()` | `[a, b, c]`; empty list is `[]`. Elements are separated by `", "`. | O(n) | O(n) |

**Structural invariants** (checked by a package-private method used only in tests):

1. `(head == null) == (tail == null) == (size == 0)`
2. If non-empty, `tail.next == null`
3. The number of nodes reachable from `head` equals `size`
4. `tail` is the last node reachable from `head`

**Intentional breaking changes** from current behaviour, all to be recorded in `docs/design-decisions.md`:

- `getMax`/`getMin` return `Optional<E>` instead of `null`.
- Null elements and null thresholds fail fast with a defined exception.
- Class renamed `MyLinkedList` → `SinglyLinkedList` (OD-4).

## 8. Test matrix

| Area | Cases |
|---|---|
| `append` / `size` / `isEmpty` | empty list; one element; many elements; size tracks each append; null rejected and list unchanged afterward |
| Order and iteration | insertion order preserved; iterator yields all elements; exhausted iterator throws `NoSuchElementException`; `remove()` throws `UnsupportedOperationException` |
| `toString` | empty, one element, several (one dedicated test; other tests avoid string assertions) |
| `getFiltered` | empty list; none above; all above; mixed; threshold equal to elements (excluded, strict `>`); duplicates above threshold kept; negative values; original unchanged; result independent of original (appending to result does not affect source); null threshold rejected |
| `getMax` / `getMin` | empty → `Optional.empty()`; single; all equal; max/min at head, middle, tail; duplicates of the extreme; negatives; extremes such as `Integer.MIN_VALUE`/`MAX_VALUE` |
| Tie-breaking | two elements that compare equal but are distinct objects; first occurrence returned (reference equality assertion), using a test-local `Comparable` |
| Genericity | list of `String` and a test-local `Comparable` type prove it is not `Integer`-specific |
| Randomized | seeded `Random`; for 200 iterations, build lists of random length, compare size, iteration, min, max, and filter against `ArrayList`/`Collections` oracles; run invariant check after every operation |
| Invariants | invariant check after each step of a scripted sequence, including appending to the result of `getFiltered` |

## 9. Non-functional requirements

- **Reproducibility:** `./mvnw verify` succeeds on a clean checkout on Linux, macOS, and Windows with only a JDK installed.
- **Speed:** full build plus tests under 60 seconds in CI; the whole suite under 5 seconds locally.
- **Determinism:** no test depends on wall-clock time, ordering of hash iteration, or unseeded randomness.
- **Security and supply chain:** no secrets; workflow permissions minimal; third-party actions pinned; dependency versions pinned and no release newer than two weeks adopted without review.
- **Readability:** Javadoc on every public type and method stating the contract; no unexplained cleverness.
- **Honesty:** docs never describe planned work as complete.

## 10. Decisions and open questions

Each has a default. Implementation proceeds with the default unless the owner overrides it before work starts.

| ID | Decision | Default | Rationale | Alternative |
|---|---|---|---|---|
| OD-1 | Repo name | `java-dsa-lab`; owner renames in GitHub settings | Names the language, the topic, and the educational intent; no trailing hyphen | `java-dsa-portfolio`, `dsa-in-java` |
| OD-2 | Java baseline | 21 LTS | Current LTS line; records available if wanted later | 17, if the audience or toolchain requires it |
| OD-3 | `Numbers` | Delete; use `Integer`; tests add a custom `Comparable` | Wrapper adds mutability risk (`setValue` on an element in a list) and no value; history preserves the original | Keep as an immutable `record Numbers(int value)` |
| OD-4 | Class name | Rename to `SinglyLinkedList` | Phase 3 adds stack and queue; `MyLinkedList` will be ambiguous | Keep `MyLinkedList` to limit churn |
| OD-5 | Empty min/max | `Optional<E>` | Absence is in the type; no null checks leak to callers | Throw `NoSuchElementException`; keep `null` |
| OD-6 | Maven Wrapper | Include | Only a JDK is needed; CI and local use the same command | Require installed Maven |
| OD-7 | Base package | `io.github.thrill4n.dsa` | Reverse-DNS convention for a GitHub-hosted project | Any owner-preferred prefix |

## 11. Success metrics

| Metric | Target | How verified |
|---|---|---|
| Clean-clone build | Passes with one command | Clone into a temp directory and run `./mvnw verify` |
| CI gate works | Red on a deliberately failing test, green on revert | Throwaway branch (not merged) |
| Test sensitivity | Changing `>` to `>=` in `getFiltered`, or removing the tail update in `append`, makes tests fail | Manual mutation check before merge |
| Contract coverage | Every public method has at least one test per documented behaviour | Review against section 7 |
| Repo hygiene | No generated or IDE files tracked | `git ls-files` inspection |
| Doc accuracy | Every method name and command in docs exists and works | Reviewer runs each documented command |

Line-coverage percentage is reported as a diagnostic only and is not a gate.

## 12. Risks

| Risk | Impact | Mitigation |
|---|---|---|
| Restricted network prevents downloading Maven dependencies in the implementation environment | Cannot run the build; tempting to claim success unverified | Report exactly which commands ran; never claim a passing build that was not run; owner runs verification locally |
| Behaviour change surprises the author (`Optional`, null rejection) | Rework | Characterization tests first; each change in its own commit; decisions recorded |
| Scope creep into Phase 3 (stack, queue) | Delays the foundation | Out-of-scope list; reviewer rejects extras |
| Over-engineering the build (plugins, gates) | Fragile pipeline | Only compiler, surefire, and wrapper in Phase 1 |
| Unpinned CI actions or dependencies | Supply-chain exposure | Pin to commit SHAs or exact versions; enable Dependabot |
| Windows line-ending issues with the wrapper | Broken `mvnw` on checkout | `.gitattributes` forcing LF for shell scripts |
| Repo rename breaks the CI badge URL | Cosmetic | Derive owner/repo from the remote after the rename; GitHub redirects the old name |

## 13. Traceability to `PROBLEMS.md`

| Finding | Addressed by |
|---|---|
| 1 Scope and identity misaligned | FR-16, OD-1, status table showing planned vs. done |
| 2 Not a buildable project | FR-1, FR-2, FR-3 |
| 3 No automated tests | FR-10, FR-11, FR-12 |
| 4 Implicit behaviour | FR-8, section 7 |
| 5 `Numbers` inheritance | FR-7, OD-3 |
| 6 O(n²) append | FR-5 |
| 7 Documentation inconsistent | FR-16, FR-17 |
| 8 Generated and IDE files | FR-19 |
| 9 No CI | FR-13, FR-14 |
| 10 Learning objectives invisible | FR-17 (for the list only; the remaining structures follow in later phases) |

## 14. Release criteria

All P0 requirements met; all section 11 metrics met or explicitly waived by the owner in the PR; every open decision either at its default or overridden and recorded; PR merged to the default branch through CI.

## 15. Follow-ups (not in this PRD)

Phase 3 (stack, queue, binary search, sorts), Phase 4 (hash table, heap, BST, graph), Phase 5 (workflow demo), then optionally formatting, static analysis, coverage reporting, and benchmarks.