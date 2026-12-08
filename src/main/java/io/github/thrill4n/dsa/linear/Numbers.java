package io.github.thrill4n.dsa.linear;

public class Numbers extends MyLinkedList<Numbers> implements Comparable<Numbers> {
    private int number;

    public Numbers() {
    }

    public Numbers(int value) {
        this.number = value;
    }

    public int getValue() {
        return number;
    }

    public void setValue(int number) {
        this.number = number;
    }

    @Override
    public int compareTo(Numbers other) {
        return Integer.compare(this.number, other.number);
    }

    @Override
    public String toString() {
        return Integer.toString(number);
    }
}