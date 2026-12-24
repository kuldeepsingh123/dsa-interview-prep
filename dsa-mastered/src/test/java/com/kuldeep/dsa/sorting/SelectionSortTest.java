package com.kuldeep.dsa.sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SelectionSortTest {

    @Test
    void sortsExample() {
        int[] nums = {5, 1, 4, 2, 8};
        SelectionSort.sort(nums);
        assertArrayEquals(new int[] {1, 2, 4, 5, 8}, nums);
    }

    @Test
    void sortsAllSharedCasesIncludingEdgeCases() {
        SortingTestCases.verify(SelectionSort::sort);
    }
}
