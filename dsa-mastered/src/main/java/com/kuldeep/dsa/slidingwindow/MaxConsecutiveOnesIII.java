package com.kuldeep.dsa.slidingwindow;

/**
 * 1004. Max Consecutive Ones III (Medium): https://leetcode.com/problems/max-consecutive-ones-iii/
 *
 * Given a binary array nums and an integer k, return the maximum number of consecutive 1's in
 * the array if you can flip at most k 0's.
 *
 * Example 1: Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2  Output: 6
 *            Explanation: [1,1,1,0,0,1,1,1,1,1,1], flipping the 0's at indices 5 and 10
 * Example 2: Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3  Output: 10
 *
 * Constraints: 1 <= nums.length <= 10^5; nums[i] is 0 or 1; 0 <= k <= nums.length
 *
 * Approach: Variable sliding window holding at most k zeros. Grow right and count zeros;
 * while the window has more than k zeros, move left. The longest valid window is the answer.
 * Time: O(n)  Space: O(1)
 */
public final class MaxConsecutiveOnesIII {

    private MaxConsecutiveOnesIII() {
    }

    public static int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeros = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeros++;
            }
            while (zeros > k) { // too many flips needed: shrink from the left
                if (nums[left] == 0) {
                    zeros--;
                }
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
