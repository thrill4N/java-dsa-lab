package io.github.thrill4n.dsa.linear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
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

    /** Orders by key only, so two distinct instances can compare equal. */
    private record Tagged(int key, String tag) implements Comparable<Tagged> {
        @Override
        public int compareTo(Tagged other) {
            return Integer.compare(key, other.key);
        }
    }

    private static SinglyLinkedList<Integer> listOf(Integer... values) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        for (Integer v : values) {
            list.append(v);
        }
        return list;
    }

    private static <E extends Comparable<? super E>> List<E> contents(SinglyLinkedList<E> list) {
        List<E> out = new ArrayList<>();
        for (E e : list) {
            out.add(e);
        }
        return out;
    }

    @Nested
    @DisplayName("append, size and isEmpty")
    class AppendAndSize {

        @Test
        @DisplayName("a new list is empty")
        void newListIsEmpty() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            assertTrue(list.isEmpty());
            assertEquals(0, list.size());
            assertTrue(list.invariantsHold());
        }

        @Test
        @DisplayName("size grows with each append and invariants hold at every step")
        void sizeTracksAppends() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            for (int i = 1; i <= 10; i++) {
                list.append(i);
                assertEquals(i, list.size());
                assertFalse(list.isEmpty());
                assertTrue(list.invariantsHold());
            }
        }

        @Test
        @DisplayName("a null element is rejected and the list is unchanged")
        void nullElementRejected() {
            SinglyLinkedList<Integer> list = listOf(1, 2);

            assertThrows(NullPointerException.class, () -> list.append(null));

            assertEquals(List.of(1, 2), contents(list));
            assertEquals(2, list.size());
            assertTrue(list.invariantsHold());
        }

        @Test
        @DisplayName("a null element is rejected on an empty list too")
        void nullElementRejectedWhenEmpty() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            assertThrows(NullPointerException.class, () -> list.append(null));

            assertTrue(list.isEmpty());
            assertTrue(list.invariantsHold());
        }

        @Test
        @DisplayName("appending a large number of elements stays correct")
        void largeList() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
            int n = 100_000;

            for (int i = 0; i < n; i++) {
                list.append(i);
            }

            assertEquals(n, list.size());
            assertEquals(Optional.of(n - 1), list.getMax());
            assertEquals(Optional.of(0), list.getMin());
            assertTrue(list.invariantsHold());
        }
    }

    @Nested
    @DisplayName("iteration and toString")
    class IterationAndToString {

        @Test
        @DisplayName("iteration yields elements in insertion order, including duplicates")
        void insertionOrder() {
            assertEquals(List.of(3, 1, 2, 1), contents(listOf(3, 1, 2, 1)));
        }

        @Test
        @DisplayName("iterating an empty list yields nothing")
        void emptyIteration() {
            assertFalse(new SinglyLinkedList<Integer>().iterator().hasNext());
        }

        @Test
        @DisplayName("next() on an exhausted iterator throws NoSuchElementException")
        void exhaustedIterator() {
            Iterator<Integer> it = listOf(1).iterator();
            it.next();

            assertThrows(NoSuchElementException.class, it::next);
        }

        @Test
        @DisplayName("remove() is unsupported")
        void removeUnsupported() {
            Iterator<Integer> it = listOf(1, 2).iterator();
            it.next();

            assertThrows(UnsupportedOperationException.class, it::remove);
        }

        @Test
        @DisplayName("independent iterators do not interfere")
        void independentIterators() {
            SinglyLinkedList<Integer> list = listOf(1, 2, 3);
            Iterator<Integer> a = list.iterator();
            Iterator<Integer> b = list.iterator();

            assertEquals(1, a.next());
            assertEquals(2, a.next());
            assertEquals(1, b.next());
        }

        @Test
        @DisplayName("toString uses the documented [a, b, c] format")
        void toStringFormat() {
            assertEquals("[]", new SinglyLinkedList<Integer>().toString());
            assertEquals("[7]", listOf(7).toString());
            assertEquals("[1, 2, 3]", listOf(1, 2, 3).toString());
        }
    }

    @Nested
    @DisplayName("getFiltered")
    class GetFiltered {

        @Test
        @DisplayName("keeps only elements strictly greater than the threshold, in order")
        void strictlyGreater() {
            SinglyLinkedList<Integer> list = listOf(0, 1, 2, 6, 5, 8, 4, 10);

            assertEquals(List.of(6, 8, 10), contents(list.getFiltered(5)));
        }

        @Test
        @DisplayName("matches the example in the README: (1,2,5,4,6,3,7,9) with 4 gives (5,6,7,9)")
        void readmeExample() {
            SinglyLinkedList<Integer> list = listOf(1, 2, 5, 4, 6, 3, 7, 9);

            assertEquals(List.of(5, 6, 7, 9), contents(list.getFiltered(4)));
        }

        @Test
        @DisplayName("an empty list yields an empty list")
        void emptyList() {
            SinglyLinkedList<Integer> result = new SinglyLinkedList<Integer>().getFiltered(5);

            assertTrue(result.isEmpty());
            assertTrue(result.invariantsHold());
        }

        @Test
        @DisplayName("nothing above the threshold yields an empty list")
        void noneAbove() {
            assertTrue(listOf(1, 2, 3).getFiltered(5).isEmpty());
        }

        @Test
        @DisplayName("everything above the threshold yields all elements")
        void allAbove() {
            assertEquals(List.of(6, 7, 8), contents(listOf(6, 7, 8).getFiltered(5)));
        }

        @Test
        @DisplayName("elements equal to the threshold are excluded")
        void equalExcluded() {
            assertTrue(listOf(7, 7, 7).getFiltered(7).isEmpty());
            assertEquals(List.of(7, 7, 7), contents(listOf(7, 7, 7).getFiltered(5)));
        }

        @Test
        @DisplayName("duplicates above the threshold are all kept")
        void duplicatesKept() {
            assertEquals(List.of(9, 9, 6), contents(listOf(9, 1, 9, 6, 2).getFiltered(5)));
        }

        @Test
        @DisplayName("negative values and extremes are compared correctly")
        void negativesAndExtremes() {
            SinglyLinkedList<Integer> list = listOf(Integer.MIN_VALUE, -3, 0, Integer.MAX_VALUE);

            assertEquals(List.of(-3, 0, Integer.MAX_VALUE), contents(list.getFiltered(Integer.MIN_VALUE)));
            assertTrue(list.getFiltered(Integer.MAX_VALUE).isEmpty());
        }

        @Test
        @DisplayName("the original list is not modified")
        void originalUnchanged() {
            SinglyLinkedList<Integer> list = listOf(1, 9, 3);

            list.getFiltered(2);

            assertEquals(List.of(1, 9, 3), contents(list));
            assertTrue(list.invariantsHold());
        }

        @Test
        @DisplayName("the result is an independent list that can grow without affecting the source")
        void resultIsIndependent() {
            SinglyLinkedList<Integer> list = listOf(1, 9, 3);

            SinglyLinkedList<Integer> result = list.getFiltered(2);
            result.append(100);

            assertNotSame(list, result);
            assertEquals(List.of(9, 3, 100), contents(result));
            assertEquals(List.of(1, 9, 3), contents(list));
            assertTrue(result.invariantsHold());
            assertTrue(list.invariantsHold());
        }

        @Test
        @DisplayName("a null threshold is rejected, even for an empty list")
        void nullThreshold() {
            assertThrows(NullPointerException.class, () -> listOf(1).getFiltered(null));
            assertThrows(NullPointerException.class, () -> new SinglyLinkedList<Integer>().getFiltered(null));
        }
    }

    @Nested
    @DisplayName("getMax and getMin")
    class MinMax {

        @Test
        @DisplayName("an empty list yields empty Optionals")
        void emptyList() {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

            assertEquals(Optional.empty(), list.getMax());
            assertEquals(Optional.empty(), list.getMin());
        }

        @Test
        @DisplayName("a single element is both minimum and maximum")
        void single() {
            SinglyLinkedList<Integer> list = listOf(42);

            assertEquals(Optional.of(42), list.getMax());
            assertEquals(Optional.of(42), list.getMin());
        }

        @Test
        @DisplayName("all-equal elements give that value")
        void allEqual() {
            SinglyLinkedList<Integer> list = listOf(7, 7, 7);

            assertEquals(Optional.of(7), list.getMax());
            assertEquals(Optional.of(7), list.getMin());
        }

        @Test
        @DisplayName("extremes found at the head, in the middle and at the tail")
        void extremePositions() {
            assertEquals(Optional.of(9), listOf(9, 1, 2).getMax());
            assertEquals(Optional.of(9), listOf(1, 9, 2).getMax());
            assertEquals(Optional.of(9), listOf(1, 2, 9).getMax());
            assertEquals(Optional.of(0), listOf(0, 5, 6).getMin());
            assertEquals(Optional.of(0), listOf(5, 0, 6).getMin());
            assertEquals(Optional.of(0), listOf(5, 6, 0).getMin());
        }

        @Test
        @DisplayName("duplicate extremes and negative values are handled")
        void duplicatesAndNegatives() {
            SinglyLinkedList<Integer> list = listOf(-3, -10, 4, -10, 4, 0);

            assertEquals(Optional.of(4), list.getMax());
            assertEquals(Optional.of(-10), list.getMin());
        }

        @Test
        @DisplayName("Integer.MIN_VALUE and Integer.MAX_VALUE are handled without overflow")
        void integerExtremes() {
            SinglyLinkedList<Integer> list = listOf(0, Integer.MAX_VALUE, Integer.MIN_VALUE);

            assertEquals(Optional.of(Integer.MAX_VALUE), list.getMax());
            assertEquals(Optional.of(Integer.MIN_VALUE), list.getMin());
        }

        @Test
        @DisplayName("ties return the first occurrence in list order")
        void tiesReturnFirstOccurrence() {
            Tagged firstLow = new Tagged(1, "first-low");
            Tagged secondLow = new Tagged(1, "second-low");
            Tagged firstHigh = new Tagged(9, "first-high");
            Tagged secondHigh = new Tagged(9, "second-high");
            SinglyLinkedList<Tagged> list = new SinglyLinkedList<>();
            list.append(secondLow);
            list.append(firstHigh);
            list.append(firstLow);
            list.append(secondHigh);

            assertSame(firstHigh, list.getMax().orElseThrow());
            assertSame(secondLow, list.getMin().orElseThrow());
        }
    }

    @Nested
    @DisplayName("genericity")
    class Genericity {

        @Test
        @DisplayName("works with Strings, not just Integers")
        void strings() {
            SinglyLinkedList<String> list = new SinglyLinkedList<>();
            list.append("pear");
            list.append("apple");
            list.append("fig");

            assertEquals(Optional.of("pear"), list.getMax());
            assertEquals(Optional.of("apple"), list.getMin());
            assertEquals(List.of("pear"), contents(list.getFiltered("grape")));
        }
    }

    @Nested
    @DisplayName("randomized comparison with standard-library oracles")
    class Randomized {

        @Test
        @DisplayName("matches ArrayList and Collections for 200 seeded random lists")
        void matchesOracle() {
            Random random = new Random(42);

            for (int round = 0; round < 200; round++) {
                int length = random.nextInt(50);
                SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
                List<Integer> oracle = new ArrayList<>();

                for (int i = 0; i < length; i++) {
                    int value = random.nextInt(41) - 20; // narrow range forces duplicates
                    list.append(value);
                    oracle.add(value);
                    assertTrue(list.invariantsHold(), "invariants after append, round " + round);
                }

                assertEquals(oracle.size(), list.size());
                assertEquals(oracle, contents(list));
                if (oracle.isEmpty()) {
                    assertEquals(Optional.empty(), list.getMax());
                    assertEquals(Optional.empty(), list.getMin());
                } else {
                    assertEquals(Optional.of(Collections.max(oracle)), list.getMax());
                    assertEquals(Optional.of(Collections.min(oracle)), list.getMin());
                }

                int threshold = random.nextInt(41) - 20;
                SinglyLinkedList<Integer> filtered = list.getFiltered(threshold);
                List<Integer> expected = oracle.stream().filter(v -> v > threshold).toList();
                assertEquals(expected, contents(filtered));
                assertTrue(filtered.invariantsHold(), "invariants of filtered list, round " + round);
                assertEquals(oracle, contents(list), "source unchanged, round " + round);
            }
        }
    }
}
