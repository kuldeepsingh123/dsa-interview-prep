package com.kuldeep.dsa.math;

/**
 * Problem: Find the greatest common divisor of two integers, and their least common multiple.
 * Example: gcd(48, 18) = 6 ; lcm(4, 6) = 12 ; gcd(0, 5) = 5
 * Pattern: Math (Euclidean algorithm)
 * Approach:
 *  - Euclid: gcd(a, b) = gcd(b, a % b), and gcd(a, 0) = a.
 *  - Work with absolute values in long so Integer.MIN_VALUE does not overflow on abs().
 *  - lcm(a, b) = |a / gcd(a, b) * b|: divide first to keep the intermediate small.
 *  - Brute force: try every divisor from min(a, b) down to 1.
 * Time: O(log(min(a, b))) | Space: O(1) iterative
 */
public final class GCD {

    private GCD() {
    }

    /** Optimal: iterative Euclid. gcd(0, 0) is defined as 0. */
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    /** Recursive Euclid. */
    public static long gcdRecursive(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (b == 0) {
            return a;
        }
        return gcdRecursive(b, a % b);
    }

    /** Least common multiple; lcm with 0 is 0. */
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a / gcd(a, b) * b);
    }

    /** Brute force: largest number dividing both. O(min(a, b)). */
    public static long gcdBruteForce(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (a == 0) {
            return b;
        }
        if (b == 0) {
            return a;
        }
        for (long divisor = Math.min(a, b); divisor > 1; divisor--) {
            if (a % divisor == 0 && b % divisor == 0) {
                return divisor;
            }
        }
        return 1;
    }
}
