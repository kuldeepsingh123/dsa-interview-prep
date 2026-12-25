package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MinCoinChangeTest {

    @Test
    void classicExample() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {1, 2, 5}, 11));
    }

    @Test
    void greedyWouldFail() {
        // Greedy picks 4 + 1 + 1 = 3 coins; optimal is 3 + 3 = 2 coins.
        assertEquals(2, MinCoinChange.coinChange(new int[] {1, 3, 4}, 6));
    }

    @Test
    void impossibleAmount() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {2}, 3));
        assertEquals(-1, MinCoinChange.coinChange(new int[0], 3));
        assertEquals(-1, MinCoinChange.coinChange(null, 3));
    }

    @Test
    void zeroAmountAndLargeAmount() {
        assertEquals(0, MinCoinChange.coinChange(new int[] {1}, 0));
        assertEquals(0, MinCoinChange.coinChange(null, 0));
        assertEquals(20, MinCoinChange.coinChange(new int[] {186, 419, 83, 408}, 6249));
    }

    @Test
    void negativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {1}, -1));
    }

    @Test
    void nonPositiveCoinsThrow() {
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {-1}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {1, 0}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {0}, 0));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChangeRecursive(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChangeRecursive(new int[] {-1}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChangeRecursive(new int[] {1, 0}, 3));
    }

    @Test
    void recursiveMatchesForSmallAmounts() {
        int[] coins = {1, 3, 4};
        for (int amount = 0; amount <= 15; amount++) {
            assertEquals(MinCoinChange.coinChange(coins, amount), MinCoinChange.coinChangeRecursive(coins, amount));
        }
        assertEquals(-1, MinCoinChange.coinChangeRecursive(new int[] {2}, 3));
    }
}
