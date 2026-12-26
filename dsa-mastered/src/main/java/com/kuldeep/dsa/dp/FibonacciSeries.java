package com.kuldeep.dsa.dp;

/**
 * 509. Fibonacci Number (Easy): https://leetcode.com/problems/fibonacci-number/
 *
 * F(0) = 0, F(1) = 1, and F(n) = F(n - 1) + F(n - 2) for n > 1. Given n, return F(n).
 *
 * Example 1: Input: n = 2  Output: 1  Explanation: F(2) = F(1) + F(0) = 1 + 0 = 1
 * Example 2: Input: n = 3  Output: 2  Explanation: F(3) = F(2) + F(1) = 1 + 1 = 2
 * Example 3: Input: n = 4  Output: 3  Explanation: F(4) = F(3) + F(2) = 2 + 1 = 3
 *
 * Constraints: 0 <= n <= 30 (LeetCode). This version returns a long, exact up to n = 92.
 *
 * Approach: Bottom-up DP keeping only the last two values (fib). Top-down alternative:
 * plain recursion plus a memo array, so each F(k) is computed once (fibMemo).
 * Time: O(n)  Space: O(1) for fib, O(n) for fibMemo (memo + recursion stack)
 */
public final class FibonacciSeries {

    private FibonacciSeries() {
    }

    public static long fib(int n) {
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

    public static long fibMemo(int n) {
        return fibMemo(n, new long[n + 1]);
    }

    private static long fibMemo(int n, long[] memo) {
        if (n < 2) {
            return n;
        }
        if (memo[n] == 0) { // 0 = not computed yet (F(n) > 0 for every n >= 1)
            memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        }
        return memo[n];
    }
}
