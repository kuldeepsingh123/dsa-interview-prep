package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class MaxSumSubarrayOfSizeKTest {

    @Test
    void example1() {
        assertEquals(9, MaxSumSubarrayOfSizeK.maxSum(new int[] {2, 1, 5, 1, 3, 2}, 3));
    }

    @Test
    void example2() {
        assertEquals(7, MaxSumSubarrayOfSizeK.maxSum(new int[] {2, 3, 4, 1, 5}, 2));
    }

    @Test
    void example3AllNegative() {
        assertEquals(-3, MaxSumSubarrayOfSizeK.maxSum(new int[] {-1, -2, -3}, 2));
    }

    @Test
    void kIsOne() {
        assertEquals(8, MaxSumSubarrayOfSizeK.maxSum(new int[] {3, -1, 8, 2}, 1));
    }

    @Test
    void kIsWholeArray() {
        assertEquals(12, MaxSumSubarrayOfSizeK.maxSum(new int[] {3, -1, 8, 2}, 4));
    }

    @Test
    void bestWindowAtTheEnd() {
        assertEquals(19, MaxSumSubarrayOfSizeK.maxSum(new int[] {1, 1, 1, 9, 10}, 2));
    }

    @Test
    void largestInput() {
        int[] nums = new int[100_000];
        Arrays.fill(nums, 10_000);
        assertEquals(1_000_000_000, MaxSumSubarrayOfSizeK.maxSum(nums, 100_000));
    }
}
