package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CoinChangePermutationsTest {

    @Test
    void classicExample() {
        assertEquals(7, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 4));
        assertEquals(13, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    void stepsOfOneAndTwoAreFibonacci() {
        // Climbing stairs: ways(n) = F(n + 1).
        assertEquals(FibonacciSeries.fib(11), CoinChangePermutations.countWays(new int[] {1, 2}, 10));
    }

    @Test
    void impossibleAndZeroAmount() {
        assertEquals(0, CoinChangePermutations.countWays(new int[] {9}, 3));
        assertEquals(1, CoinChangePermutations.countWays(new int[] {1, 2}, 0));
        assertEquals(1, CoinChangePermutations.countWays(null, 0));
    }

    @Test
    void largeCountUsesLong() {
        // ways(60) with steps {1,2} = F(61) = 2504730781961 (> Integer.MAX_VALUE).
        assertEquals(2504730781961L, CoinChangePermutations.countWays(new int[] {1, 2}, 60));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> CoinChangePermutations.countWays(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> CoinChangePermutations.countWays(new int[] {-2}, 3));
    }

    @Test
    void recursiveMatches() {
        int[] coins = {1, 2, 3};
        for (int amount = 0; amount <= 15; amount++) {
            assertEquals(CoinChangePermutations.countWays(coins, amount),
                    CoinChangePermutations.countWaysRecursive(coins, amount));
        }
    }
}
