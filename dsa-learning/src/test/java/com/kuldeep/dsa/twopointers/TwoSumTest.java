package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("TwoSum (LC 1 / LC 167)")
class TwoSumTest {

    @Test
    @DisplayName("twoSum: [2,7,11,15], 9 -> [0,1]; [3,2,4], 6 -> [1,2]; [3,3], 6 -> [0,1]")
    void unsortedHashMap() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 2}, TwoSum.twoSum(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSum(new int[] {3, 3}, 6)); // duplicates
    }

    @Test
    @DisplayName("twoSumSorted: [2,7,11,15], 9 -> [0,1]; [-3,0,3,8], 0 -> [0,2]")
    void sortedTwoPointers() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.twoSumSorted(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {0, 2}, TwoSum.twoSumSorted(new int[] {-3, 0, 3, 8}, 0));
    }

    @Test
    @DisplayName("negatives work; [MAX,MAX] with target -2 -> [] (sum must not overflow)")
    void negativesAndOverflow() {
        assertArrayEquals(new int[] {0, 2}, TwoSum.twoSum(new int[] {-1, -2, -3, -4}, -4));
        int[] big = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertArrayEquals(new int[0], TwoSum.twoSum(big, -2)); // would match if sum overflowed
        assertArrayEquals(new int[0], TwoSum.twoSumSorted(big, -2));
    }

    @Test
    @DisplayName("no pair, null, one element, empty -> []")
    void noSolutionAndEdgeCases() {
        assertArrayEquals(new int[0], TwoSum.twoSum(new int[] {1, 2, 3}, 100));
        assertArrayEquals(new int[0], TwoSum.twoSum(null, 1));
        assertArrayEquals(new int[0], TwoSum.twoSum(new int[] {5}, 5));
        assertArrayEquals(new int[0], TwoSum.twoSumSorted(new int[0], 0));
    }

}
