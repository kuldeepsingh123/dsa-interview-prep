package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

class CoinChangeCombinationsTest {

    @Test
    void classicExample() {
        assertEquals(4, CoinChangeCombinations.countWays(new int[] {1, 2, 5}, 5));
    }

    @Test
    void orderDoesNotMatter() {
        // {1,2,3} -> 5: 5 combinations vs 13 permutations.
        assertEquals(5, CoinChangeCombinations.countWays(new int[] {1, 2, 3}, 5));
        assertEquals(13, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    void impossibleAndZeroAmount() {
        assertEquals(0, CoinChangeCombinations.countWays(new int[] {2}, 3));
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {10}, 10));
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {1, 2}, 0)); // the empty combination
        assertEquals(1, CoinChangeCombinations.countWays(null, 0));
        assertEquals(0, CoinChangeCombinations.countWays(null, 4));
    }

    @Test
    void largeCountUsesLong() {
        assertEquals(292, CoinChangeCombinations.countWays(new int[] {1, 5, 10, 25, 50}, 100));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWays(new int[] {-1}, 3));
    }

    @Test
    void recursiveRejectsNonPositiveCoinsInsteadOfOverflowingTheStack() {
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWaysRecursive(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWaysRecursive(new int[] {-1}, 3));
        assertThrows(IllegalArgumentException.class, () -> CoinChangeCombinations.countWaysRecursive(new int[] {1, 0}, 3));
    }

    @Test
    void overflowThrowsInsteadOfWrapping() {
        // Coins 1..n count the partitions of n: p(405) fits in a long, p(406) does not.
        assertEquals(9147679068859117602L, CoinChangeCombinations.countWays(IntStream.rangeClosed(1, 405).toArray(), 405));
        assertThrows(ArithmeticException.class,
                () -> CoinChangeCombinations.countWays(IntStream.rangeClosed(1, 406).toArray(), 406));
    }

    @Test
    void recursiveMatches() {
        int[] coins = {1, 2, 5};
        for (int amount = 0; amount <= 20; amount++) {
            assertEquals(CoinChangeCombinations.countWays(coins, amount),
                    CoinChangeCombinations.countWaysRecursive(coins, amount));
        }
    }
}
