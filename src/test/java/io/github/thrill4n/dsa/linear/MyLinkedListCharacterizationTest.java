package io.github.thrill4n.dsa.linear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("SinglyLinkedList characterization")
class MyLinkedListCharacterizationTest {

    @Test
    @DisplayName("filters strictly greater elements in insertion order")
    void filtersStrictlyGreaterElementsInOrder() {
        SinglyLinkedList<Numbers> list = new SinglyLinkedList<>();
        for (int value : new int[] {0, 1, 2, 6, 5, 8, 4, 10}) {
            list.append(new Numbers(value));
        }

        assertEquals("[6, 8, 10]", list.getFiltered(new Numbers(5)).toString());
    }

    @Test
    @DisplayName("reports null extrema and an empty filtered list for an empty list")
    void emptyListReturnsNullExtrema() {
        SinglyLinkedList<Numbers> list = new SinglyLinkedList<>();

        assertEquals("[]", list.getFiltered(new Numbers(5)).toString());
        assertNull(list.getMax());
        assertNull(list.getMin());
        assertEquals("[]", list.toString());
    }

    @Test
    @DisplayName("preserves repeated equal values")
    void preservesRepeatedValues() {
        SinglyLinkedList<Numbers> list = new SinglyLinkedList<>();
        list.append(new Numbers(7));
        list.append(new Numbers(7));
        list.append(new Numbers(7));

        assertEquals("[7, 7, 7]", list.getFiltered(new Numbers(5)).toString());
        assertEquals("7", list.getMax().toString());
        assertEquals("7", list.getMin().toString());
    }

    @Test
    @DisplayName("filters an all-below list to empty")
    void filtersAllBelowValues() {
        SinglyLinkedList<Numbers> list = new SinglyLinkedList<>();
        list.append(new Numbers(1));
        list.append(new Numbers(2));
        list.append(new Numbers(3));

        assertEquals("[]", list.getFiltered(new Numbers(5)).toString());
        assertEquals("3", list.getMax().toString());
        assertEquals("1", list.getMin().toString());
    }
}
