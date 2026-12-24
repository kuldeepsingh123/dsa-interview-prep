package com.kuldeep.dsa.bits;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Every element of the array appears exactly twice except one, which appears
 *          once. Find that lonely element. (LeetCode 136 / HackerRank "Lonely Integer")
 * Example: [4, 1, 2, 1, 2] -> 4 ; [-3, 7, 7] -> -3
 * Pattern: Bit manipulation (XOR)
 * Approach:
 *  - XOR rules: a ^ a = 0, a ^ 0 = a, and XOR is commutative/associative.
 *  - XOR all numbers together: every pair cancels to 0, leaving the lonely number.
 *  - Works for negatives and zero as well, with no extra memory.
 *  - Brute force: count occurrences in a HashMap and return the one with count 1.
 * Time: O(n) | Space: O(1)
 */
public final class LonelyInteger {

    private LonelyInteger() {
    }

    /** Optimal: XOR everything. */
    public static int findLonely(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input must contain at least one element");
        }
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    /** Brute force: frequency map. O(n) time, O(n) space. */
    public static int findLonelyWithMap(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input must contain at least one element");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.merge(num, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        throw new IllegalArgumentException("No element appears exactly once");
    }
}
