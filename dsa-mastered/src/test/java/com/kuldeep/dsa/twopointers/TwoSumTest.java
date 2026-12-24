package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class TwoSumTest {

    @Test
    void unsortedHashMap() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 2}, TwoSum.twoSum(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {3, 3}, 6)); // duplicates
    }

    @Test
    void sortedTwoPointers() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSumSorted(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {0, 2}, TwoSum.twoSumSorted(new int[] {-3, 0, 3, 8}, 0));
    }

    @Test
    void negativesAndOverflow() {
        assertArrayEquals(new int[] {0, 2}, TwoSum.twoSum(new int[] {-1, -2, -3, -4}, -4));
        int[] big = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertArrayEquals(new int[0], TwoSum.twoSum(big, -2)); // would match if sum overflowed
        assertArrayEquals(new int[0], TwoSum.twoSumSorted(big, -2));
        assertArrayEquals(new int[0], TwoSum.twoSumBruteForce(big, -2));
    }

    @Test
    void noSolutionAndEdgeCases() {
        assertArrayEquals(new int[0], TwoSum.twoSum(new int[] {1, 2, 3}, 100));
        assertArrayEquals(new int[0], TwoSum.twoSum(null, 1));
        assertArrayEquals(new int[0], TwoSum.twoSum(new int[] {5}, 5));
        assertArrayEquals(new int[0], TwoSum.twoSumSorted(new int[0], 0));
    }

    @Test
    void bruteForceMatches() {
        assertArrayEquals(new int[] {1, 2}, TwoSum.twoSumBruteForce(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[0], TwoSum.twoSumBruteForce(null, 6));
    }
}
