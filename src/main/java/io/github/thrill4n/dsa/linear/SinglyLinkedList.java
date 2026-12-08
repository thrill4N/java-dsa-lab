package io.github.thrill4n.dsa.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

/**
 * A non-thread-safe singly linked list of non-null comparable elements.
 *
 * @param <E> element type, comparable to itself or one of its supertypes
 */
public final class SinglyLinkedList<E extends Comparable<? super E>> implements Iterable<E> {
    private static final class Node<E> {
        private final E data;
        private Node<E> next;

        private Node(E data) {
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
     * Appends an element to the end of the list in O(1) time.
     *
     * @param data non-null element to append
     * @throws NullPointerException if {@code data} is null; the list is unchanged
     */
    public void append(E data) {
        Objects.requireNonNull(data, "data must not be null");
        appendNode(data);
    }

    /**
     * Returns the number of elements in O(1) time.
     *
     * @return the number of elements
     */
    public int size() {
        return size;
    }

    /**
     * Reports whether this list is empty in O(1) time.
     *
     * @return {@code true} if the list has no elements
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns a new list containing the elements strictly greater than
     * {@code threshold}, preserving their original order.
     *
     * <p>The receiver is unchanged. The returned list has distinct nodes but
     * shares element references with this list. Runs in O(n) time and uses
     * O(k) extra space for k matching elements.
     *
     * @param threshold non-null exclusive lower bound
     * @return a non-null filtered list
     * @throws NullPointerException if {@code threshold} is null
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
     * Returns the largest element according to {@code compareTo}, keeping the
     * first element when values compare equally.
     *
     * @return the largest element, or an empty {@link Optional} if this list is empty
     */
    public Optional<E> getMax() {
        if (head == null) {
            return Optional.empty();
        }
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
     * Returns the smallest element according to {@code compareTo}, keeping the
     * first element when values compare equally.
     *
     * @return the smallest element, or an empty {@link Optional} if this list is empty
     */
    public Optional<E> getMin() {
        if (head == null) {
            return Optional.empty();
        }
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
     * Returns an iterator over this list in insertion order.
     *
     * <p>Each step takes O(1) time. The iterator does not support removal and
     * is not fail-fast; behaviour after structural modification is unspecified.
     *
     * @return an iterator over the elements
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
     * Runs in O(n) time and uses O(n) space.
     *
     * @return a string representation of this list
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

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
     * Checks the structural invariants, for use by package tests.
     *
     * @return {@code true} if head, tail, and size are consistent
     */
    boolean invariantsHold() {
        if ((head == null) != (tail == null) || (head == null) != (size == 0)) {
            return false;
        }

        int nodeCount = 0;
        Node<E> last = null;
        for (Node<E> current = head; current != null; current = current.next) {
            nodeCount++;
            last = current;
        }
        return nodeCount == size && last == tail && (tail == null || tail.next == null);
    }
}