package com.kuldeep.dsa.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Return the n-th Fibonacci number, F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2),
 *          and the first n numbers of the series. (LeetCode 509)
 * Example: fib(10) = 55 ; series(7) = [0, 1, 1, 2, 3, 5, 8]
 * Pattern: Dynamic programming (bottom-up with two variables)
 * Approach:
 *  - Each value depends only on the previous two, so keep just two variables.
 *  - Use long: F(92) is the largest Fibonacci number that fits in a long.
 *  - Naive recursion recomputes the same subproblems: O(2^n).
 *  - Memoised recursion fixes that (top-down DP) at the cost of O(n) space.
 * Time: O(n) | Space: O(1)
 */
public final class FibonacciSeries {

    /** F(92) is the largest Fibonacci number that fits in a long. */
    public static final int MAX_N_FOR_LONG = 92;

    private FibonacciSeries() {
    }

    /** Optimal: iterative with two variables. */
    public static long fib(int n) {
        validate(n);
        if (n < 2) {
            return n;
        }
        long previous = 0;
        long current = 1;
        for (int i = 2; i <= n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    /** First 'count' Fibonacci numbers, starting from F(0). */
    public static List<Long> series(int count) {
        if (count < 0 || count > MAX_N_FOR_LONG + 1) {
            throw new IllegalArgumentException("count must be between 0 and " + (MAX_N_FOR_LONG + 1));
        }
        List<Long> numbers = new ArrayList<>();
        long previous = 0;
        long current = 1;
        for (int i = 0; i < count; i++) {
            numbers.add(previous);
            long next = previous + current;
            previous = current;
            current = next;
        }
        return numbers;
    }

    /** Top-down DP: recursion with a memo array. */
    public static long fibMemo(int n) {
        validate(n);
        long[] memo = new long[n + 1];
        return fibMemo(n, memo);
    }

    private static long fibMemo(int n, long[] memo) {
        if (n < 2) {
            return n;
        }
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    /** Brute force: plain recursion. O(2^n) - only for explaining why DP is needed. */
    public static long fibRecursive(int n) {
        validate(n);
        if (n < 2) {
            return n;
        }
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    private static void validate(int n) {
        if (n < 0 || n > MAX_N_FOR_LONG) {
            throw new IllegalArgumentException("n must be between 0 and " + MAX_N_FOR_LONG + ": " + n);
        }
    }
}
