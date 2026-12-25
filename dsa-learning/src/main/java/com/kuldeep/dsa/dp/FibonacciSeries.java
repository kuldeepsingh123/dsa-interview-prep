package com.kuldeep.dsa.dp;

import java.util.List;

/**
 * Fibonacci Number (LeetCode 509, Easy)
 *
 * F(0) = 0, F(1) = 1, F(n) = F(n - 1) + F(n - 2). Implement:
 *   - fib(n): the n-th Fibonacci number;
 *   - series(count): the first count Fibonacci numbers, starting from F(0).
 *
 * Example 1:
 *   Input:  fib(10)
 *   Output: 55
 * Example 2:
 *   Input:  fib(92)
 *   Output: 7540113804746346429   (the largest Fibonacci number that fits in a long)
 * Example 3:
 *   Input:  series(7)
 *   Output: [0, 1, 1, 2, 3, 5, 8]
 *
 * Constraints:
 *   - fib: 0 <= n <= 92, otherwise throw IllegalArgumentException.
 *   - series: 0 <= count <= 93, otherwise throw IllegalArgumentException; count 0 gives [].
 */
public final class FibonacciSeries {

    private FibonacciSeries() {
    }

    /** The n-th Fibonacci number. */
    public static long fib(int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** The first count Fibonacci numbers, from F(0). */
    public static List<Long> series(int count) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
