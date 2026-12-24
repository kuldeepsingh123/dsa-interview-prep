package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FibonacciSeriesTest {

    @Test
    void baseCases() {
        assertEquals(0, FibonacciSeries.fib(0));
        assertEquals(1, FibonacciSeries.fib(1));
        assertEquals(1, FibonacciSeries.fib(2));
    }

    @Test
    void typicalValues() {
        assertEquals(55, FibonacciSeries.fib(10));
        assertEquals(6765, FibonacciSeries.fib(20));
    }

    @Test
    void largestValueThatFitsInLong() {
        assertEquals(7540113804746346429L, FibonacciSeries.fib(92));
        assertEquals(7540113804746346429L, FibonacciSeries.fibMemo(92));
        assertTrue(FibonacciSeries.fib(92) > 0); // no overflow into negatives
    }

    @Test
    void series() {
        assertEquals(List.of(0L, 1L, 1L, 2L, 3L, 5L, 8L), FibonacciSeries.series(7));
        assertTrue(FibonacciSeries.series(0).isEmpty());
        assertEquals(93, FibonacciSeries.series(93).size());
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.fib(-1));
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.fib(93));
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.series(-1));
    }

    @Test
    void allVersionsAgree() {
        for (int n = 0; n <= 25; n++) {
            long expected = FibonacciSeries.fib(n);
            assertEquals(expected, FibonacciSeries.fibMemo(n));
            assertEquals(expected, FibonacciSeries.fibRecursive(n));
        }
    }
}
