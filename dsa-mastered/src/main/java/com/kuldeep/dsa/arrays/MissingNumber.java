package com.kuldeep.dsa.arrays;

/**
 * Problem: An array contains n distinct numbers taken from the range [0, n].
 *          Exactly one number in the range is missing; return it. (LeetCode 268)
 * Example: [3, 0, 1] -> 2 ; [9,6,4,2,3,5,7,0,1] -> 8
 * Pattern: Bit manipulation (XOR) / Math
 * Approach:
 *  - XOR every index 0..n and every value; equal numbers cancel out (a ^ a = 0).
 *  - What remains is the number that appears only in the index range: the missing one.
 *  - Alternative: expected sum n(n+1)/2 minus actual sum, computed in long to avoid overflow.
 * Time: O(n) | Space: O(1)
 */
public final class MissingNumber {

    private MissingNumber() {
    }

    /** Optimal: XOR of indices and values. No overflow risk at all. */
    public static int missingNumber(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        int result = nums.length; // n is part of the range but has no index
        for (int i = 0; i < nums.length; i++) {
            result ^= i;
            result ^= nums[i];
        }
        return result;
    }

    /** Alternative: Gauss sum formula, using long so n(n+1)/2 cannot overflow. */
    public static int missingNumberBySum(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        long n = nums.length;
        long expectedSum = n * (n + 1) / 2;
        long actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return (int) (expectedSum - actualSum);
    }
}
