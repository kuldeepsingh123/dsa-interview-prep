package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("509. Fibonacci Number (Easy)")
class FibonacciSeriesTest {

    @Test
    @DisplayName("LeetCode examples: fib(2) = 1, fib(3) = 2, fib(4) = 3")
    void leetCodeExamples() {
        assertEquals(1, FibonacciSeries.fib(2));
        assertEquals(2, FibonacciSeries.fib(3));
        assertEquals(3, FibonacciSeries.fib(4));
    }

    @Test
    @DisplayName("base cases: fib(0) = 0, fib(1) = 1")
    void baseCases() {
        assertEquals(0, FibonacciSeries.fib(0));
        assertEquals(1, FibonacciSeries.fib(1));
    }

    @Test
    @DisplayName("fib(30) = 832040 (LeetCode upper bound)")
    void upperLeetCodeBound() {
        assertEquals(832040, FibonacciSeries.fib(30));
    }

    @Test
    @DisplayName("fib(92) = 7540113804746346429 (needs long; largest that fits)")
    void largestThatFitsInLong() {
        assertEquals(7540113804746346429L, FibonacciSeries.fib(92));
    }

    @Test
    @DisplayName("fibMemo(n) == fib(n) for n = 0..92")
    void memoMatchesIterative() {
        for (int n = 0; n <= 92; n++) {
            assertEquals(FibonacciSeries.fib(n), FibonacciSeries.fibMemo(n));
        }
    }
}
