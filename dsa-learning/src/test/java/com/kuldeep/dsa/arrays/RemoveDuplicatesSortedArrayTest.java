package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("RemoveDuplicatesSortedArray (LC 26)")
class RemoveDuplicatesSortedArrayTest {

    @Test
    @DisplayName("[0,0,1,1,1,2,2,3,3,4] -> k = 5, first 5 = [0,1,2,3,4]")
    void removesDuplicates() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = RemoveDuplicatesSortedArray.removeDuplicates(nums);
        assertEquals(5, k);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("negatives [-3,-3,-1,0,0] -> [-3,-1,0]; all same [7,7,7] -> k = 1")
    void negativesAndAllSame() {
        int[] nums = {-3, -3, -1, 0, 0};
        int k = RemoveDuplicatesSortedArray.removeDuplicates(nums);
        assertArrayEquals(new int[] {-3, -1, 0}, Arrays.copyOf(nums, k));

        int[] same = {7, 7, 7};
        assertEquals(1, RemoveDuplicatesSortedArray.removeDuplicates(same));
    }

    @Test
    @DisplayName("no duplicates [1,2,3] -> k = 3, array unchanged")
    void noDuplicatesUnchanged() {
        int[] nums = {1, 2, 3};
        assertEquals(3, RemoveDuplicatesSortedArray.removeDuplicates(nums));
        assertArrayEquals(new int[] {1, 2, 3}, nums);
    }

    @Test
    @DisplayName("null -> 0, [] -> 0, [9] -> 1")
    void edgeCases() {
        assertEquals(0, RemoveDuplicatesSortedArray.removeDuplicates(null));
        assertEquals(0, RemoveDuplicatesSortedArray.removeDuplicates(new int[0]));
        assertEquals(1, RemoveDuplicatesSortedArray.removeDuplicates(new int[] {9}));
    }
}
