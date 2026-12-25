package com.kuldeep.dsa.sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

/** Shared cases so every sorting algorithm is checked against the same inputs. */
final class SortingTestCases {

    private SortingTestCases() {
    }

    static void verify(Consumer<int[]> sorter) {
        int[][] cases = {
            {5, 1, 4, 2, 8},
            {64, 25, 12, 22, 11},
            {1, 2, 3, 4, 5},              // already sorted
            {5, 4, 3, 2, 1},              // reverse sorted
            {3, -1, 0, -7, 3, 3},         // negatives + duplicates
            {Integer.MAX_VALUE, Integer.MIN_VALUE, 0},
            {42},
            {}
        };
        for (int[] input : cases) {
            assertSortsLikeArraysSort(sorter, input);
        }

        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] input = random.ints(random.nextInt(50), -100, 100).toArray();
            assertSortsLikeArraysSort(sorter, input);
        }

        assertDoesNotThrow(() -> sorter.accept(null));
    }

    private static void assertSortsLikeArraysSort(Consumer<int[]> sorter, int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);
        int[] actual = input.clone();
        sorter.accept(actual);
        assertArrayEquals(expected, actual, "input: " + Arrays.toString(input));
    }
}
