package com.kuldeep.dsa.math;

/**
 * Greatest Common Divisor and Least Common Multiple (no direct LeetCode equivalent;
 * related: LeetCode 1979)
 *
 * Implement:
 *   - gcd(a, b): the largest non-negative number that divides both a and b;
 *   - lcm(a, b): the smallest non-negative number divisible by both a and b.
 *
 * Example 1:
 *   Input:  gcd(48, 18)
 *   Output: 6
 * Example 2:
 *   Input:  gcd(-48, 18)
 *   Output: 6
 * Example 3:
 *   Input:  lcm(4, 6)
 *   Output: 12
 *
 * Constraints:
 *   - Inputs may be negative; results are never negative.
 *   - gcd(0, x) = |x|, and gcd(0, 0) = 0. lcm with a 0 argument is 0.
 *   - gcd(Integer.MIN_VALUE, 0) = 2147483648.
 *   - lcm(Integer.MAX_VALUE, Integer.MAX_VALUE - 1) must not overflow.
 */
public final class GCD {

    private GCD() {
    }

    /** Greatest common divisor, never negative. */
    public static long gcd(long a, long b) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Least common multiple, never negative. */
    public static long lcm(long a, long b) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
