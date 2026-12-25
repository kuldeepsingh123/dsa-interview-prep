package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("FibonacciSeries (LC 509)")
class FibonacciSeriesTest {

    @Test
    @DisplayName("fib(0) = 0, fib(1) = 1, fib(2) = 1")
    void baseCases() {
        assertEquals(0, FibonacciSeries.fib(0));
        assertEquals(1, FibonacciSeries.fib(1));
        assertEquals(1, FibonacciSeries.fib(2));
    }

    @Test
    @DisplayName("fib(10) = 55, fib(20) = 6765")
    void typicalValues() {
        assertEquals(55, FibonacciSeries.fib(10));
        assertEquals(6765, FibonacciSeries.fib(20));
    }

    @Test
    @DisplayName("fib(92) = 7540113804746346429 (largest that fits in a long, no overflow)")
    void largestValueThatFitsInLong() {
        assertEquals(7540113804746346429L, FibonacciSeries.fib(92));
        assertTrue(FibonacciSeries.fib(92) > 0); // no overflow into negatives
    }

    @Test
    @DisplayName("series(7) -> [0,1,1,2,3,5,8]; series(0) -> []; series(93) has 93 values")
    void series() {
        assertEquals(List.of(0L, 1L, 1L, 2L, 3L, 5L, 8L), FibonacciSeries.series(7));
        assertTrue(FibonacciSeries.series(0).isEmpty());
        assertEquals(93, FibonacciSeries.series(93).size());
    }

    @Test
    @DisplayName("fib(-1), fib(93), series(-1) -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.fib(-1));
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.fib(93));
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.series(-1));
    }

}
