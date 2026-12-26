package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classic: Maximum Sum Subarray of Size K (Easy; fixed-size sliding window)")
class MaxSumSubarrayOfSizeKTest {

    @Test
    @DisplayName("nums [2,1,5,1,3,2], k 3 -> 9 ([5,1,3])")
    void example1() {
        assertEquals(9, MaxSumSubarrayOfSizeK.maxSum(new int[] {2, 1, 5, 1, 3, 2}, 3));
    }

    @Test
    @DisplayName("nums [2,3,4,1,5], k 2 -> 7 ([3,4])")
    void example2() {
        assertEquals(7, MaxSumSubarrayOfSizeK.maxSum(new int[] {2, 3, 4, 1, 5}, 2));
    }

    @Test
    @DisplayName("nums [-1,-2,-3], k 2 -> -3 (all negative)")
    void example3AllNegative() {
        assertEquals(-3, MaxSumSubarrayOfSizeK.maxSum(new int[] {-1, -2, -3}, 2));
    }

    @Test
    @DisplayName("k 1 -> the largest element")
    void kIsOne() {
        assertEquals(8, MaxSumSubarrayOfSizeK.maxSum(new int[] {3, -1, 8, 2}, 1));
    }

    @Test
    @DisplayName("k = nums.length -> sum of the whole array")
    void kIsWholeArray() {
        assertEquals(12, MaxSumSubarrayOfSizeK.maxSum(new int[] {3, -1, 8, 2}, 4));
    }

    @Test
    @DisplayName("best window is the last one")
    void bestWindowAtTheEnd() {
        assertEquals(19, MaxSumSubarrayOfSizeK.maxSum(new int[] {1, 1, 1, 9, 10}, 2));
    }

    @Test
    @DisplayName("10^5 elements of 10^4, k = 10^5 -> 10^9 (fits in int)")
    void largestInput() {
        int[] nums = new int[100_000];
        Arrays.fill(nums, 10_000);
        assertEquals(1_000_000_000, MaxSumSubarrayOfSizeK.maxSum(nums, 100_000));
    }
}
