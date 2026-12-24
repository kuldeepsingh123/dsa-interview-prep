package com.kuldeep.dsa.bits;

/**
 * Problem: Swap two integers without using a temporary variable.
 *          (Java passes primitives by value, so we swap two slots of an array.)
 * Example: a = 5, b = 10 -> a = 10, b = 5
 * Pattern: Bit manipulation (XOR) / arithmetic
 * Approach:
 *  - XOR: a = a ^ b; b = a ^ b (gives old a); a = a ^ b (gives old b).
 *  - Arithmetic: a = a + b; b = a - b; a = a - b. In Java int overflow wraps around,
 *    and the wrap cancels out, so the result is still correct even for large values.
 *  - Pitfall: if both refer to the SAME slot (i == j), XOR zeroes it. Guard against it.
 *  - In real code a temp variable is clearer and just as fast; this is a trick question.
 * Time: O(1) | Space: O(1)
 */
public final class SwapWithoutThirdVariable {

    private SwapWithoutThirdVariable() {
    }

    /** XOR swap of nums[i] and nums[j]. */
    public static void swapXor(int[] nums, int i, int j) {
        validate(nums, i, j);
        if (i == j) {
            return; // x ^ x = 0 would wipe the value
        }
        nums[i] = nums[i] ^ nums[j];
        nums[j] = nums[i] ^ nums[j];
        nums[i] = nums[i] ^ nums[j];
    }

    /** Arithmetic swap of nums[i] and nums[j]. */
    public static void swapArithmetic(int[] nums, int i, int j) {
        validate(nums, i, j);
        if (i == j) {
            return; // a - a = 0 would wipe the value
        }
        nums[i] = nums[i] + nums[j];
        nums[j] = nums[i] - nums[j];
        nums[i] = nums[i] - nums[j];
    }

    /** Convenience: returns {b, a} for a pair {a, b} using XOR. */
    public static int[] swapPair(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        return new int[] {a, b};
    }

    private static void validate(int[] nums, int i, int j) {
        if (nums == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (i < 0 || j < 0 || i >= nums.length || j >= nums.length) {
            throw new IndexOutOfBoundsException("Indices out of range: " + i + ", " + j);
        }
    }
}
