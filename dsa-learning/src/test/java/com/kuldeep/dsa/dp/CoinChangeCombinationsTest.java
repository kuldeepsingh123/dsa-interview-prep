package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("518. Coin Change II (Medium)")
class CoinChangeCombinationsTest {

    @Test
    @DisplayName("coins [1,2,5], amount 5 -> 4")
    void example1() {
        assertEquals(4, CoinChangeCombinations.countWays(new int[] {1, 2, 5}, 5));
    }

    @Test
    @DisplayName("coins [2], amount 3 -> 0 (impossible)")
    void example2() {
        assertEquals(0, CoinChangeCombinations.countWays(new int[] {2}, 3));
    }

    @Test
    @DisplayName("coins [10], amount 10 -> 1 (single coin)")
    void example3() {
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {10}, 10));
    }

    @Test
    @DisplayName("amount 0 -> 1 (the empty combination)")
    void zeroAmount() {
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {1, 2}, 0));
    }

    @Test
    @DisplayName("coins [1,2,3], amount 5 -> 5 (13 if order mattered)")
    void orderDoesNotMatter() {
        assertEquals(5, CoinChangeCombinations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    @DisplayName("coins [1,5,10,25,50], amount 100 -> 292")
    void usCoins() {
        assertEquals(292, CoinChangeCombinations.countWays(new int[] {1, 5, 10, 25, 50}, 100));
    }

    @Test
    @DisplayName("coins 1..200, amount 200 -> 3972999029388 (needs long)")
    void largeCountNeedsLong() {
        int[] coins = new int[200];
        for (int i = 0; i < coins.length; i++) {
            coins[i] = i + 1;
        }
        assertEquals(3972999029388L, CoinChangeCombinations.countWays(coins, 200));
    }
}
