# Proposed changes and roadmap

This roadmap summarizes `PRD.md`, issue #1, and the project follow-ups. The original `PROPOSED-CHANGES.md` referenced by the issue was not present in the checkout or Git history; this is a derived planning summary, not a verbatim copy.

## Phase 1 — Foundation and quality gate

**Status:** Implemented locally in this branch; pull-request CI and the owner's red/green CI demonstration remain pending.

- Establish Maven, JDK 21, the Maven Wrapper, standard packages, and pinned build dependencies.
- Define and test the singly linked list contract, including O(1) append, iteration, null rejection, and Optional extrema.
- Add repository hygiene, CI, Dependabot, and documentation.

## Phase 3 — Core linear and algorithmic exercises

**Status:** Planned; no implementation is included in Phase 1.

- Add stack and queue implementations.
- Add binary search and sorting exercises.
- Give each structure or algorithm its own contract, tests, documentation, and review.

## Phase 4 — Additional structures

**Status:** Planned; no implementation is included in Phase 1.

- Consider hash table, heap, binary search tree, and graph implementations.
- Record complexity and design trade-offs alongside tests.

## Phase 5 — Applied example

**Status:** Planned; no implementation is included in Phase 1.

- Build a ticket-workflow demo using the earlier structures only after their contracts are established.

## Deferred

- Benchmarks, coverage thresholds, formatters, and static-analysis gates.
- Maven Central publishing and additional data structures outside the roadmap.
