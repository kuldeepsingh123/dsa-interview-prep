package com.kuldeep.dsa.slidingwindow;

/**
 * Classic: Maximum Sum Subarray of Size K (Easy; fixed-size sliding window)
 *
 * Given an integer array nums and an integer k, return the largest sum of any contiguous
 * subarray of exactly k elements.
 *
 * Example 1: Input: nums = [2,1,5,1,3,2], k = 3  Output: 9  Explanation: [5,1,3]
 * Example 2: Input: nums = [2,3,4,1,5], k = 2  Output: 7  Explanation: [3,4]
 * Example 3: Input: nums = [-1,-2,-3], k = 2  Output: -3  Explanation: [-1,-2]
 *
 * Constraints: 1 <= k <= nums.length <= 10^5; -10^4 <= nums[i] <= 10^4
 *
 * Approach: Fixed-size sliding window. Sum the first k elements, then slide one step at a time:
 * add the element entering on the right and subtract the one leaving on the left.
 * Time: O(n)  Space: O(1)
 */
public final class MaxSumSubarrayOfSizeK {

    private MaxSumSubarrayOfSizeK() {
    }

    public static int maxSum(int[] nums, int k) {
        int window = 0;
        for (int i = 0; i < k; i++) {
            window += nums[i];
        }
        int best = window;
        for (int i = k; i < nums.length; i++) {
            window += nums[i] - nums[i - k]; // add the new right element, drop the old left one
            best = Math.max(best, window);
        }
        return best;
    }
}
