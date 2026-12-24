package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class MergeSortedArraysTest {

    @Test
    void mergesInPlace() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        MergeSortedArrays.merge(nums1, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, nums1);
    }

    @Test
    void emptySecondOrFirst() {
        int[] nums1 = {1};
        MergeSortedArrays.merge(nums1, 1, new int[0], 0);
        assertArrayEquals(new int[] {1}, nums1);

        int[] onlySlots = {0};
        MergeSortedArrays.merge(onlySlots, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, onlySlots);
    }

    @Test
    void negativesAndAllSecondSmaller() {
        int[] nums1 = {4, 5, 6, 0, 0, 0};
        MergeSortedArrays.merge(nums1, 3, new int[] {-3, -2, -1}, 3);
        assertArrayEquals(new int[] {-3, -2, -1, 4, 5, 6}, nums1);
    }

    @Test
    void mergeIntoNewArray() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4},
                MergeSortedArrays.mergeIntoNew(new int[] {1, 2, 4}, new int[] {1, 3, 4}));
        assertArrayEquals(new int[] {1, 2}, MergeSortedArrays.mergeIntoNew(null, new int[] {1, 2}));
        assertArrayEquals(new int[0], MergeSortedArrays.mergeIntoNew(null, null));
    }
}
