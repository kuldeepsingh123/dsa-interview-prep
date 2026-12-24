package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class RemoveDuplicatesSortedArrayTest {

    @Test
    void removesDuplicates() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = RemoveDuplicatesSortedArray.removeDuplicates(nums);
        assertEquals(5, k);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, Arrays.copyOf(nums, k));
    }

    @Test
    void negativesAndAllSame() {
        int[] nums = {-3, -3, -1, 0, 0};
        int k = RemoveDuplicatesSortedArray.removeDuplicates(nums);
        assertArrayEquals(new int[] {-3, -1, 0}, Arrays.copyOf(nums, k));

        int[] same = {7, 7, 7};
        assertEquals(1, RemoveDuplicatesSortedArray.removeDuplicates(same));
    }

    @Test
    void noDuplicatesUnchanged() {
        int[] nums = {1, 2, 3};
        assertEquals(3, RemoveDuplicatesSortedArray.removeDuplicates(nums));
        assertArrayEquals(new int[] {1, 2, 3}, nums);
    }

    @Test
    void edgeCases() {
        assertEquals(0, RemoveDuplicatesSortedArray.removeDuplicates(null));
        assertEquals(0, RemoveDuplicatesSortedArray.removeDuplicates(new int[0]));
        assertEquals(1, RemoveDuplicatesSortedArray.removeDuplicates(new int[] {9}));
    }
}
