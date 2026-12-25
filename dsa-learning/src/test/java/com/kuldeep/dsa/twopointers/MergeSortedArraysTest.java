package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MergeSortedArrays (LC 88)")
class MergeSortedArraysTest {

    @Test
    @DisplayName("[1,2,3,0,0,0] + [2,5,6] -> [1,2,2,3,5,6] in place")
    void mergesInPlace() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        MergeSortedArrays.merge(nums1, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, nums1);
    }

    @Test
    @DisplayName("empty nums2 leaves nums1 unchanged; m = 0 copies nums2 in")
    void emptySecondOrFirst() {
        int[] nums1 = {1};
        MergeSortedArrays.merge(nums1, 1, new int[0], 0);
        assertArrayEquals(new int[] {1}, nums1);

        int[] onlySlots = {0};
        MergeSortedArrays.merge(onlySlots, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, onlySlots);
    }

    @Test
    @DisplayName("all of nums2 smaller and negative: [4,5,6] + [-3,-2,-1] -> [-3,-2,-1,4,5,6]")
    void negativesAndAllSecondSmaller() {
        int[] nums1 = {4, 5, 6, 0, 0, 0};
        MergeSortedArrays.merge(nums1, 3, new int[] {-3, -2, -1}, 3);
        assertArrayEquals(new int[] {-3, -2, -1, 4, 5, 6}, nums1);
    }

    @Test
    @DisplayName("mergeIntoNew([1,2,4],[1,3,4]) -> [1,1,2,3,4,4]; null treated as empty")
    void mergeIntoNewArray() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4},
                MergeSortedArrays.mergeIntoNew(new int[] {1, 2, 4}, new int[] {1, 3, 4}));
        assertArrayEquals(new int[] {1, 2}, MergeSortedArrays.mergeIntoNew(null, new int[] {1, 2}));
        assertArrayEquals(new int[0], MergeSortedArrays.mergeIntoNew(null, null));
    }
}
