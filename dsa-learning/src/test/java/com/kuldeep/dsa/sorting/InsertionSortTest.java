package com.kuldeep.dsa.sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("InsertionSort")
class InsertionSortTest {

    @Test
    @DisplayName("[5,1,4,2,8] -> [1,2,4,5,8]")
    void sortsExample() {
        int[] nums = {5, 1, 4, 2, 8};
        InsertionSort.sort(nums);
        assertArrayEquals(new int[] {1, 2, 4, 5, 8}, nums);
    }

    @Test
    @DisplayName("matches Arrays.sort on sorted, reversed, duplicates, negatives, extremes, [], [x], 100 random arrays; null is a no-op")
    void sortsAllSharedCasesIncludingEdgeCases() {
        SortingTestCases.verify(InsertionSort::sort);
    }
}
