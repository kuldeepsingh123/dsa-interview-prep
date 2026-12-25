package com.kuldeep.dsa.math;

import java.math.BigInteger;

/**
 * Factorial (no LeetCode equivalent)
 *
 * n! = 1 * 2 * ... * n, and 0! = 1. Implement:
 *   - factorial(n): returns a long;
 *   - factorialBig(n): returns a BigInteger, for any n >= 0.
 *
 * Example 1:
 *   Input:  factorial(5)
 *   Output: 120
 * Example 2:
 *   Input:  factorial(20)
 *   Output: 2432902008176640000   (the largest factorial that fits in a long)
 * Example 3:
 *   Input:  factorialBig(21)
 *   Output: 51090942171709440000
 *
 * Constraints:
 *   - factorial: n > 20 throws ArithmeticException (it would overflow).
 *   - Both: n < 0 throws IllegalArgumentException.
 */
public final class Factorial {

    private Factorial() {
    }

    /** n! as a long. */
    public static long factorial(int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** n! as a BigInteger. */
    public static BigInteger factorialBig(int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
