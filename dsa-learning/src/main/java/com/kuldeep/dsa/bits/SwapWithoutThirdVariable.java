package com.kuldeep.dsa.bits;

/**
 * Swap Two Numbers Without a Temporary Variable (no LeetCode equivalent)
 *
 * Swap nums[i] and nums[j] in place WITHOUT a temporary variable, in two ways:
 *   - swapXor: using only the XOR operator;
 *   - swapArithmetic: using only addition and subtraction.
 *
 * Example 1:
 *   Input:  nums = [5, 10], i = 0, j = 1
 *   Output: nums = [10, 5]
 * Example 2:
 *   Input:  nums = [-7, 3, 99], i = 0, j = 2
 *   Output: nums = [99, 3, -7]
 * Example 3:
 *   Input:  nums = [Integer.MAX_VALUE, Integer.MAX_VALUE - 5], swapArithmetic(nums, 0, 1)
 *   Output: [Integer.MAX_VALUE - 5, Integer.MAX_VALUE]   (must work even if intermediate sums overflow)
 *
 * Constraints:
 *   - i == j must leave the value unchanged.
 *   - A null array throws IllegalArgumentException.
 *   - An index outside the array throws IndexOutOfBoundsException.
 */
public final class SwapWithoutThirdVariable {

    private SwapWithoutThirdVariable() {
    }

    /** Swap using XOR only. */
    public static void swapXor(int[] nums, int i, int j) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Swap using + and - only. */
    public static void swapArithmetic(int[] nums, int i, int j) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
