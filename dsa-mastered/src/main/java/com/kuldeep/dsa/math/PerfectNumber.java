package com.kuldeep.dsa.math;

/**
 * Problem: A perfect number equals the sum of its positive divisors excluding itself.
 *          Return true if n is perfect. (LeetCode 507)
 * Example: 28 = 1 + 2 + 4 + 7 + 14 -> true ; 6 -> true ; 12 -> false
 * Pattern: Math (divisor pairs up to sqrt(n))
 * Approach:
 *  - Divisors come in pairs (i, n / i), and one of each pair is <= sqrt(n).
 *  - Start the sum at 1 (always a proper divisor for n > 1), loop i from 2 while i * i <= n.
 *  - Add i and n / i, but only once when they are equal (perfect squares).
 *  - Sum in long; n <= 1 is never perfect.
 * Time: O(sqrt(n)) | Space: O(1)
 */
public final class PerfectNumber {

    private PerfectNumber() {
    }

    /** Optimal: divisor pairs up to sqrt(n). */
    public static boolean isPerfect(int number) {
        if (number <= 1) {
            return false;
        }
        long sum = 1;
        for (long i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                sum += i;
                long pair = number / i;
                if (pair != i) {
                    sum += pair;
                }
            }
        }
        return sum == number;
    }

    /** Brute force: check every number below n. O(n). */
    public static boolean isPerfectBruteForce(int number) {
        if (number <= 1) {
            return false;
        }
        long sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }
}
