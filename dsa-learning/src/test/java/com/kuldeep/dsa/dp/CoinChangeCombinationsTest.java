package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CoinChangeCombinations (LC 518)")
class CoinChangeCombinationsTest {

    @Test
    @DisplayName("[1,2,5], amount 5 -> 4 combinations")
    void classicExample() {
        assertEquals(4, CoinChangeCombinations.countWays(new int[] {1, 2, 5}, 5));
    }

    @Test
    @DisplayName("[1,2,3], amount 5 -> 5 (order does not matter)")
    void orderDoesNotMatter() {
        // {1,2,3} -> 5: 5 combinations (13 if order mattered).
        assertEquals(5, CoinChangeCombinations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    @DisplayName("impossible -> 0; exact single coin -> 1; amount 0 -> 1 (even with null coins); null coins, amount 4 -> 0")
    void impossibleAndZeroAmount() {
        assertEquals(0, CoinChangeCombinations.countWays(new int[] {2}, 3));
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {10}, 10));
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {1, 2}, 0)); // the empty combination
        assertEquals(1, CoinChangeCombinations.countWays(null, 0));
        assertEquals(0, CoinChangeCombinations.countWays(null, 4));
    }

    @Test
    @DisplayName("US coins [1,5,10,25,50], amount 100 -> 292")
    void largeCountUsesLong() {
        assertEquals(292, CoinChangeCombinations.countWays(new int[] {1, 5, 10, 25, 50}, 100));
    }

    @Test
    @DisplayName("negative amount or coin <= 0 -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {-1}, 3));
    }

    @Test
    @DisplayName("coins 1..405, amount 405 -> 9147679068859117602; coins 1..406, amount 406 -> ArithmeticException")
    void overflowThrowsInsteadOfWrapping() {
        // Coins 1..n count the partitions of n: p(405) fits in a long, p(406) does not.
        assertEquals(9147679068859117602L, CoinChangeCombinations.countWays(IntStream.rangeClosed(1, 405).toArray(), 405));
        assertThrows(ArithmeticException.class,
                () -> CoinChangeCombinations.countWays(IntStream.rangeClosed(1, 406).toArray(), 406));
    }

}
