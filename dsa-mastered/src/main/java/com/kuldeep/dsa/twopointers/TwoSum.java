package com.kuldeep.dsa.twopointers;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Return the indices of the two numbers that add up to target.
 *          Unsorted input (LeetCode 1) and sorted input (LeetCode 167) are both covered.
 * Example: [2, 7, 11, 15], target 9 -> [0, 1]
 * Pattern: Two pointers (sorted) / Hashing (unsorted)
 * Approach:
 *  - Sorted array: left at start, right at end. Sum too small -> left++, too big -> right--.
 *  - Unsorted array: one pass with a map value -> index; look up (target - current).
 *  - Sums are computed in long so two large ints cannot overflow.
 *  - Return an empty array when no pair exists.
 * Time: O(n) | Space: O(1) sorted, O(n) unsorted
 */
public final class TwoSum {

    private TwoSum() {
    }

    /** Two pointers on a sorted array. Returns 0-based indices [i, j] with i < j. */
    public static int[] twoSumSorted(int[] sorted, int target) {
        if (sorted == null || sorted.length < 2) {
            return new int[0];
        }
        int left = 0;
        int right = sorted.length - 1;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum == target) {
                return new int[] {left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    /** HashMap on an unsorted array, one pass. Returns 0-based indices [i, j] with i < j. */
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0];
        }
        Map<Long, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long complement = (long) target - nums[i];
            Integer complementIndex = indexByValue.get(complement);
            if (complementIndex != null) {
                return new int[] {complementIndex, i};
            }
            indexByValue.put((long) nums[i], i);
        }
        return new int[0];
    }

    /** Brute force: check every pair. O(n^2). */
    public static int[] twoSumBruteForce(int[] nums, int target) {
        if (nums == null) {
            return new int[0];
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if ((long) nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[0];
    }
}
