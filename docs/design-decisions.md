# Design decisions

Defaults follow `PRD.md`. The project repository is already named `java-dsa-lab`.

## OD-1 — Repository name

- **Context:** The original project identity did not communicate Java, DSA, or its educational purpose.
- **Decision:** Use `java-dsa-lab`; that is already the GitHub repository name.
- **Alternative:** `java-dsa-portfolio` or `dsa-in-java`.
- **Consequence:** The README and Maven metadata identify the existing repository; no owner rename is needed.

## OD-2 — Java baseline

- **Context:** Contributors and CI need one reproducible language baseline.
- **Decision:** Require JDK 21 and configure Maven with `maven.compiler.release=21`.
- **Alternative:** Java 17.
- **Consequence:** Local builds and CI use Java 21.

## OD-3 — `Numbers`

- **Context:** `Numbers` was a mutable value wrapper that incorrectly extended the linked list.
- **Decision:** Remove it and use `Integer`; tests also cover `String` and a test-local comparable record.
- **Alternative:** Keep an immutable `Numbers` record.
- **Consequence:** The collection has no type-specific wrapper or inheritance relationship.

## OD-4 — List name

- **Context:** More structures are planned, so the generic name `MyLinkedList` would be ambiguous.
- **Decision:** Name the type `SinglyLinkedList`.
- **Alternative:** Retain `MyLinkedList`.
- **Consequence:** Existing callers must update the type name.

## OD-5 — Empty extrema

- **Context:** Returning `null` makes an absent minimum or maximum implicit.
- **Decision:** `getMin` and `getMax` return `Optional<E>`.
- **Alternative:** Throw for empty lists or continue returning `null`.
- **Consequence:** Callers handle absence explicitly.

## OD-6 — Maven Wrapper

- **Context:** A fresh checkout should build without a separately installed Maven.
- **Decision:** Commit the Maven Wrapper pinned to Maven 3.9.16.
- **Alternative:** Require a local Maven installation.
- **Consequence:** JDK 21 is the only local prerequisite; the wrapper downloads Maven.

## OD-7 — Base package

- **Context:** Source needs a stable reverse-DNS package path.
- **Decision:** Use `io.github.thrill4n.dsa`, with the list in `io.github.thrill4n.dsa.linear`.
- **Alternative:** A different owner-selected package prefix.
- **Consequence:** New structures can follow the same package convention.

## Characterization-first testing

- **Context:** The original implementation had no assertion-based tests, and Phase 1 intentionally changes its API.
- **Decision:** Add JUnit characterization tests before refactoring, then update assertions in the same commit as the null and `Optional` contract change.
- **Alternative:** Replace behavior and tests in one unrecorded step.
- **Consequence:** The intentional API changes are visible and regression tests demonstrate the strict filtering contract.
