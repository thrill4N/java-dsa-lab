package io.github.thrill4n.dsa.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

/**
 * A singly linked list of non-null, mutually comparable elements.
 *
 * <p>Educational implementation. Not thread-safe. Null elements are not
 * permitted. Prefer {@link java.util.ArrayList} or {@link java.util.ArrayDeque}
 * in production code; see {@code docs/complexity.md}.
 *
 * <p>Invariants: {@code head} and {@code tail} are both {@code null} exactly
 * when {@code size} is zero; {@code tail} is the last node reachable from
 * {@code head}; and the number of reachable nodes equals {@code size}.
 *
 * @param <E> the element type, comparable to itself or a supertype
 */
public final class SinglyLinkedList<E extends Comparable<? super E>> implements Iterable<E> {

    private static final class Node<E> {
        final E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    /** Creates an empty list. */
    public SinglyLinkedList() {
    }

    /**
     * Appends an element to the end of the list.
     *
     * <p>Time: O(1).
     *
     * @param data the element to append, never {@code null}
     * @throws NullPointerException if {@code data} is {@code null}; the list is left unchanged
     */
    public void append(E data) {
        Objects.requireNonNull(data, "data must not be null");
        appendNode(data);
    }

    /**
     * Returns the number of elements. Time: O(1).
     *
     * @return the element count
     */
    public int size() {
        return size;
    }

    /**
     * Reports whether the list has no elements. Time: O(1).
     *
     * @return {@code true} if the list is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns a new list of the elements strictly greater than the threshold,
     * in their original order.
     *
     * <p>The receiver is not modified. The result shares element references
     * with the receiver but not nodes, so appending to one list never affects
     * the other. Time: O(n). Extra space: O(k) for k matching elements.
     *
     * @param threshold the exclusive lower bound, never {@code null}
     * @return a new list, never {@code null}; empty if nothing is greater
     * @throws NullPointerException if {@code threshold} is {@code null}
     */
    public SinglyLinkedList<E> getFiltered(E threshold) {
        Objects.requireNonNull(threshold, "threshold must not be null");
        SinglyLinkedList<E> filteredList = new SinglyLinkedList<>();
        Node<E> current = head;
        while (current != null) {
            if (current.data.compareTo(threshold) > 0) {
                filteredList.appendNode(current.data);
            }
            current = current.next;
        }
        return filteredList;
    }

    /**
     * Returns the largest element according to {@code compareTo}.
     *
     * <p>If several elements compare equal to the largest, the first one in
     * list order is returned. Time: O(n). Extra space: O(1).
     *
     * @return the largest element, or an empty {@link Optional} if the list is empty
     */
    public Optional<E> getMax() {
        if (head == null) return Optional.empty();
        E max = head.data;
        Node<E> current = head.next;
        while (current != null) {
            if (current.data.compareTo(max) > 0) {
                max = current.data;
            }
            current = current.next;
        }
        return Optional.of(max);
    }

    /**
     * Returns the smallest element according to {@code compareTo}.
     *
     * <p>If several elements compare equal to the smallest, the first one in
     * list order is returned. Time: O(n). Extra space: O(1).
     *
     * @return the smallest element, or an empty {@link Optional} if the list is empty
     */
    public Optional<E> getMin() {
        if (head == null) return Optional.empty();
        E min = head.data;
        Node<E> current = head.next;
        while (current != null) {
            if (current.data.compareTo(min) < 0) {
                min = current.data;
            }
            current = current.next;
        }
        return Optional.of(min);
    }

    /**
     * Returns an iterator over the elements in list order.
     *
     * <p>{@code remove()} is unsupported. The iterator is not fail-fast:
     * behaviour after a structural modification during iteration is unspecified.
     * Each step takes O(1).
     */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private Node<E> next = head;

            @Override
            public boolean hasNext() {
                return next != null;
            }

            @Override
            public E next() {
                if (next == null) {
                    throw new NoSuchElementException();
                }
                E value = next.data;
                next = next.next;
                return value;
            }
        };
    }

    /**
     * Returns the elements as {@code [a, b, c]}; an empty list is {@code []}.
     * Time: O(n).
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    /** Links a new node at the tail in O(1) and keeps size and tail consistent. */
    private void appendNode(E data) {
        Node<E> newNode = new Node<>(data);
        if (tail == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    /**
     * Checks the structural invariants. Exists for tests only.
     *
     * @return true if head, tail and size are mutually consistent
     */
    boolean invariantsHold() {
        if ((head == null) != (tail == null) || (head == null) != (size == 0)) {
            return false;
        }
        int count = 0;
        Node<E> last = null;
        for (Node<E> n = head; n != null; n = n.next) {
            count++;
            last = n;
        }
        return count == size && last == tail && (tail == null || tail.next == null);
    }
}
