package com.kuldeep.dsa.math;

import java.math.BigInteger;

/**
 * Problem: Compute n! = 1 * 2 * ... * n, with 0! = 1.
 * Example: 5! = 120 ; 20! = 2432902008176640000 (largest factorial that fits in a long)
 * Pattern: Math / iteration (and recursion)
 * Approach:
 *  - Multiply 1..n in a loop using long.
 *  - 20! is the largest factorial that fits in long; reject larger n instead of
 *    silently overflowing (or use the BigInteger version).
 *  - Negative n is undefined: throw.
 *  - Recursive version shown for explanation: n! = n * (n-1)!.
 * Time: O(n) | Space: O(1) iterative, O(n) recursive
 */
public final class Factorial {

    /** 20! is the largest factorial that fits in a long. */
    public static final int MAX_N_FOR_LONG = 20;

    private Factorial() {
    }

    /** Optimal: iterative with long. */
    public static long factorial(int n) {
        validate(n);
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /** Recursive version. */
    public static long factorialRecursive(int n) {
        validate(n);
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    /** Arbitrary precision for any non-negative n (JDK BigInteger, no external library). */
    public static BigInteger factorialBig(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers: " + n);
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    private static void validate(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers: " + n);
        }
        if (n > MAX_N_FOR_LONG) {
            throw new ArithmeticException(n + "! overflows long; use factorialBig");
        }
    }
}
