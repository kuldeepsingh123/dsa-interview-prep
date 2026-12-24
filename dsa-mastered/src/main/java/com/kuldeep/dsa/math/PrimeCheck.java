package com.kuldeep.dsa.math;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Return true if n is prime (greater than 1 with no divisors other than 1 and n).
 *          Also list all primes up to n.
 * Example: 29 -> true ; 1 -> false ; 49 -> false ; primesUpTo(20) = [2,3,5,7,11,13,17,19]
 * Pattern: Math (trial division up to sqrt(n)) / Sieve of Eratosthenes
 * Approach:
 *  - If n has a divisor, one of them is <= sqrt(n), so only test up to sqrt(n).
 *  - Handle 2 and 3, rule out multiples of 2 and 3, then test i and i + 2 for i = 5, 11, 17...
 *    (every prime > 3 has the form 6k +/- 1).
 *  - Use long for i * i so it cannot overflow near Integer.MAX_VALUE.
 *  - For many queries, the sieve marks multiples of each prime: O(n log log n).
 * Time: O(sqrt(n)) | Space: O(1)
 */
public final class PrimeCheck {

    private PrimeCheck() {
    }

    /** Optimal single check: 6k +/- 1 trial division. */
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number <= 3) {
            return true;
        }
        if (number % 2 == 0 || number % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= number; i += 6) {
            if (number % i == 0 || number % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /** Brute force: try every divisor from 2 to n - 1. O(n). */
    public static boolean isPrimeBruteForce(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Sieve of Eratosthenes: all primes <= limit. */
    public static List<Integer> primesUpTo(int limit) {
        List<Integer> primes = new ArrayList<>();
        if (limit < 2) {
            return primes;
        }
        boolean[] composite = new boolean[limit + 1];
        for (long i = 2; i * i <= limit; i++) {
            if (!composite[(int) i]) {
                for (long multiple = i * i; multiple <= limit; multiple += i) {
                    composite[(int) multiple] = true;
                }
            }
        }
        for (int i = 2; i <= limit; i++) {
            if (!composite[i]) {
                primes.add(i);
            }
        }
        return primes;
    }
}
