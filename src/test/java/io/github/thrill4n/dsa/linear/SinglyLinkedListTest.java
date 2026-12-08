package io.github.thrill4n.dsa.linear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("SinglyLinkedList")
class SinglyLinkedListTest {

    @Nested
    @DisplayName("append, size, and emptiness")
    class AppendTests {

        @Test
        @DisplayName("tracks size and invariants after every append")
        void tracksSizeAfterEveryAppend() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            assertEquals(0, list.size());
            assertTrue(list.isEmpty());
            assertTrue(list.invariantsHold());
            for (int value = 0; value < 20; value++) {
                list.append(value);
                assertEquals(value + 1, list.size());
                assertFalse(list.isEmpty());
                assertTrue(list.invariantsHold());
            }
            assertIterableEquals(
                    List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19),
                    list);
        }

        @Test
        @DisplayName("rejects null before changing list state")
        void rejectsNullElementWithoutMutation() {
            SinglyLinkedList<Integer> list = listOf(1, 2);

            assertThrows(NullPointerException.class, () -> list.append(null));
            assertIterableEquals(List.of(1, 2), list);
            assertEquals(2, list.size());
            assertTrue(list.invariantsHold());
        }
    }

    @Nested
    @DisplayName("iteration")
    class IterationTests {

        @Test
        @DisplayName("visits elements in insertion order")
        void visitsElementsInInsertionOrder() {
            SinglyLinkedList<Integer> list = listOf(4, 1, 9, 2);

            assertIterableEquals(List.of(4, 1, 9, 2), list);
        }

        @Test
        @DisplayName("throws when exhausted and does not support removal")
        void reportsIteratorLimits() {
            Iterator<Integer> iterator = listOf(1).iterator();

            assertEquals(1, iterator.next());
            assertFalse(iterator.hasNext());
            assertThrows(NoSuchElementException.class, iterator::next);
            assertThrows(UnsupportedOperationException.class, iterator::remove);
        }

        @Test
        @DisplayName("iterates an empty list")
        void iteratesEmptyList() {
            Iterator<Integer> iterator = new SinglyLinkedList<Integer>().iterator();

            assertFalse(iterator.hasNext());
            assertThrows(NoSuchElementException.class, iterator::next);
        }
    }

    @Nested
    @DisplayName("filtering")
    class FilteringTests {

        @Test
        @DisplayName("handles empty, no-match, all-match, and strict-bound cases")
        void filtersStrictlyGreaterValues() {
            assertIterableEquals(List.of(), new SinglyLinkedList<Integer>().getFiltered(0));
            assertIterableEquals(List.of(), listOf(1, 2, 3).getFiltered(3));
            assertIterableEquals(List.of(2, 3), listOf(2, 3).getFiltered(1));
            assertIterableEquals(List.of(2, 2), listOf(-3, -1, 0, 1, 2, 2).getFiltered(1));
        }

        @Test
        @DisplayName("preserves source order and does not modify the source")
        void preservesOrderAndSource() {
            SinglyLinkedList<Integer> source = listOf(5, -2, 8, 4, 8, 1);

            SinglyLinkedList<Integer> filtered = source.getFiltered(3);

            assertIterableEquals(List.of(5, 8, 4, 8), filtered);
            assertIterableEquals(List.of(5, -2, 8, 4, 8, 1), source);
            assertEquals(6, source.size());
            assertTrue(source.invariantsHold());
            assertTrue(filtered.invariantsHold());
        }

        @Test
        @DisplayName("returns a structurally independent list")
        void resultCanBeChangedIndependently() {
            SinglyLinkedList<Integer> source = listOf(1, 2, 3);
            SinglyLinkedList<Integer> filtered = source.getFiltered(1);

            filtered.append(4);

            assertIterableEquals(List.of(1, 2, 3), source);
            assertIterableEquals(List.of(2, 3, 4), filtered);
            assertEquals(3, source.size());
            assertEquals(3, filtered.size());
            assertTrue(source.invariantsHold());
            assertTrue(filtered.invariantsHold());
        }

        @Test
        @DisplayName("rejects a null threshold without changing the source")
        void rejectsNullThresholdWithoutMutation() {
            SinglyLinkedList<Integer> source = listOf(1, 2);

            assertThrows(NullPointerException.class, () -> source.getFiltered(null));

            assertIterableEquals(List.of(1, 2), source);
            assertEquals(2, source.size());
            assertTrue(source.invariantsHold());
        }
    }

    @Nested
    @DisplayName("minimum and maximum")
    class ExtremaTests {

        @Test
        @DisplayName("returns empty optionals for an empty list")
        void returnsEmptyForEmptyList() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            assertEquals(Optional.empty(), list.getMin());
            assertEquals(Optional.empty(), list.getMax());
        }

        @Test
        @DisplayName("returns the only element of a single-element list")
        void handlesSingleElement() {
            SinglyLinkedList<Integer> list = listOf(42);

            assertEquals(Optional.of(42), list.getMin());
            assertEquals(Optional.of(42), list.getMax());
        }

        @Test
        @DisplayName("handles equal values, negative values, and integer extremes")
        void handlesEqualNegativeAndExtremeValues() {
            SinglyLinkedList<Integer> equal = listOf(7, 7, 7);
            assertEquals(Optional.of(7), equal.getMin());
            assertEquals(Optional.of(7), equal.getMax());

            SinglyLinkedList<Integer> varied =
                    listOf(0, Integer.MIN_VALUE, 17, Integer.MAX_VALUE, 17, -20);
            assertEquals(Optional.of(Integer.MIN_VALUE), varied.getMin());
            assertEquals(Optional.of(Integer.MAX_VALUE), varied.getMax());
        }

        @Test
        @DisplayName("finds extrema at the head, middle, and tail")
        void findsExtremaAtEveryPosition() {
            assertEquals(Optional.of(1), listOf(1, 2, 3).getMin());
            assertEquals(Optional.of(3), listOf(1, 2, 3).getMax());
            assertEquals(Optional.of(1), listOf(2, 1, 3).getMin());
            assertEquals(Optional.of(3), listOf(2, 3, 1).getMax());
            assertEquals(Optional.of(3), listOf(3, 2, 1).getMax());
            assertEquals(Optional.of(1), listOf(3, 2, 1).getMin());
        }

        @Test
        @DisplayName("returns the first reference among compare-equal extrema")
        void retainsFirstReferenceOnTies() {
            Tagged firstMaximum = new Tagged(3, "first maximum");
            Tagged firstMinimum = new Tagged(1, "first minimum");
            Tagged laterMaximum = new Tagged(3, "later maximum");
            Tagged laterMinimum = new Tagged(1, "later minimum");
            SinglyLinkedList<Tagged> list = new SinglyLinkedList<>();
            list.append(firstMaximum);
            list.append(firstMinimum);
            list.append(laterMaximum);
            list.append(laterMinimum);

            assertSame(firstMaximum, list.getMax().orElseThrow());
            assertSame(firstMinimum, list.getMin().orElseThrow());
        }
    }

    @Nested
    @DisplayName("generic elements and representation")
    class GenericAndRepresentationTests {

        @Test
        @DisplayName("works with strings as well as a custom comparable type")
        void supportsGenericComparableTypes() {
            SinglyLinkedList<String> strings = new SinglyLinkedList<>();
            strings.append("pear");
            strings.append("apple");
            strings.append("orange");

            assertEquals(Optional.of("apple"), strings.getMin());
            assertEquals(Optional.of("pear"), strings.getMax());
            assertIterableEquals(List.of("pear", "orange"), strings.getFiltered("apple"));

            SinglyLinkedList<Tagged> tagged = new SinglyLinkedList<>();
            tagged.append(new Tagged(2, "two"));
            tagged.append(new Tagged(1, "one"));
            assertEquals("one", tagged.getMin().orElseThrow().label());
        }

        @Test
        @DisplayName("renders empty, single, and multiple values")
        void formatsList() {
            assertEquals("[]", new SinglyLinkedList<Integer>().toString());
            assertEquals("[4]", listOf(4).toString());
            assertEquals("[4, 1, 9]", listOf(4, 1, 9).toString());
        }
    }

    @Nested
    @DisplayName("randomized oracle comparison")
    class RandomizedTests {

        @Test
        @DisplayName("matches ArrayList for 200 deterministic data sets")
        void matchesArrayListOracle() {
            Random random = new Random(42);

            for (int round = 0; round < 200; round++) {
                SinglyLinkedList<Integer> actual = new SinglyLinkedList<>();
                List<Integer> expected = new ArrayList<>();
                int length = random.nextInt(50);
                for (int index = 0; index < length; index++) {
                    int value = random.nextInt(201) - 100;
                    actual.append(value);
                    expected.add(value);
                    assertEquals(expected.size(), actual.size());
                    assertTrue(actual.invariantsHold());
                }

                assertEquals(expected.isEmpty(), actual.isEmpty());
                assertIterableEquals(expected, actual);
                assertEquals(expected.stream().min(Integer::compareTo), actual.getMin());
                assertEquals(expected.stream().max(Integer::compareTo), actual.getMax());

                int threshold = random.nextInt(201) - 100;
                List<Integer> filteredExpected =
                        expected.stream().filter(value -> value > threshold).toList();
                SinglyLinkedList<Integer> filteredActual = actual.getFiltered(threshold);
                assertIterableEquals(filteredExpected, filteredActual);
                assertTrue(actual.invariantsHold());
                assertTrue(filteredActual.invariantsHold());
            }
        }
    }

    private static SinglyLinkedList<Integer> listOf(int... values) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        for (int value : values) {
            list.append(value);
        }
        return list;
    }

    private record Tagged(int key, String label) implements Comparable<Tagged> {
        @Override
        public int compareTo(Tagged other) {
            return Integer.compare(key, other.key);
        }
    }
}
