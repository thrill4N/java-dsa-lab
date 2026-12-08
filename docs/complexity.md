# Singly linked list complexity

Let `n` be the number of elements and `k` the number matching a filter.

| Operation | Time | Extra space |
|---|---:|---:|
| `append` | O(1) | O(1) |
| `size` | O(1) | O(1) |
| `isEmpty` | O(1) | O(1) |
| `getFiltered` | O(n) | O(k) |
| `getMax` | O(n) | O(1) |
| `getMin` | O(n) | O(1) |
| `iterator` | O(1) per step | O(1) |
| `toString` | O(n) | O(n) |

The list stores one node per element plus `head`, `tail`, and `size` references/counters. Appending links through `tail` rather than traversing existing nodes. Filtering allocates new nodes for matches but shares the element references.

## When to use JDK collections

The JDK does not provide a singly linked list. `java.util.LinkedList` is doubly linked; for most production workloads, `ArrayList` or `ArrayDeque` is a better default because their contiguous storage generally has lower per-element overhead and better memory locality. Choose the collection based on the operations and API you need, not on this educational implementation.
