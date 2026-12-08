package io.github.thrill4n.dsa.linear;

public final class SinglyLinkedList<E extends Comparable<? super E>> {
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

    public void append(E data) {
        appendNode(data);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public SinglyLinkedList<E> getFiltered(E threshold) {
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

    public E getMax() {
        if (head == null) return null;
        E max = head.data;
        Node<E> current = head.next;
        while (current != null) {
            if (current.data.compareTo(max) > 0) {
                max = current.data;
            }
            current = current.next;
        }
        return max;
    }

    public E getMin() {
        if (head == null) return null;
        E min = head.data;
        Node<E> current = head.next;
        while (current != null) {
            if (current.data.compareTo(min) < 0) {
                min = current.data;
            }
            current = current.next;
        }
        return min;
    }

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