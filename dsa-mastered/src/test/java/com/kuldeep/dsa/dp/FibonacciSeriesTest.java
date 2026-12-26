package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FibonacciSeriesTest {

    @Test
    void leetCodeExamples() {
        assertEquals(1, FibonacciSeries.fib(2));
        assertEquals(2, FibonacciSeries.fib(3));
        assertEquals(3, FibonacciSeries.fib(4));
    }

    @Test
    void baseCases() {
        assertEquals(0, FibonacciSeries.fib(0));
        assertEquals(1, FibonacciSeries.fib(1));
    }

    @Test
    void upperLeetCodeBound() {
        assertEquals(832040, FibonacciSeries.fib(30));
    }

    @Test
    void largestThatFitsInLong() {
        assertEquals(7540113804746346429L, FibonacciSeries.fib(92));
    }

    @Test
    void memoMatchesIterative() {
        for (int n = 0; n <= 92; n++) {
            assertEquals(FibonacciSeries.fib(n), FibonacciSeries.fibMemo(n));
        }
    }
}
