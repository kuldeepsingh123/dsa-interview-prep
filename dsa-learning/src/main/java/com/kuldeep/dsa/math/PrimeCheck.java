package com.kuldeep.dsa.math;

import java.util.List;

/**
 * Prime Check and Primes up to N (related: LeetCode 204 Count Primes, Medium)
 *
 * Implement:
 *   - isPrime(n): true if n > 1 and has no divisors other than 1 and itself;
 *   - primesUpTo(limit): every prime <= limit, ascending.
 *
 * Example 1:
 *   Input:  isPrime(29)
 *   Output: true
 * Example 2:
 *   Input:  isPrime(49)
 *   Output: false
 * Example 3:
 *   Input:  primesUpTo(20)
 *   Output: [2, 3, 5, 7, 11, 13, 17, 19]
 *
 * Constraints:
 *   - isPrime: any int; must be fast for Integer.MAX_VALUE (which is prime).
 *   - primesUpTo: limit < 2 returns an empty list.
 */
public final class PrimeCheck {

    private PrimeCheck() {
    }

    /** True if number is prime. */
    public static boolean isPrime(int number) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** All primes <= limit, ascending. */
    public static List<Integer> primesUpTo(int limit) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
