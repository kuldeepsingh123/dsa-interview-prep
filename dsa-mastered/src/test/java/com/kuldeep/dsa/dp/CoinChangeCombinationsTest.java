package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CoinChangeCombinationsTest {

    @Test
    void example1() {
        assertEquals(4, CoinChangeCombinations.countWays(new int[] {1, 2, 5}, 5));
    }

    @Test
    void example2() {
        assertEquals(0, CoinChangeCombinations.countWays(new int[] {2}, 3));
    }

    @Test
    void example3() {
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {10}, 10));
    }

    @Test
    void zeroAmount() {
        assertEquals(1, CoinChangeCombinations.countWays(new int[] {1, 2}, 0));
    }

    @Test
    void orderDoesNotMatter() {
        assertEquals(5, CoinChangeCombinations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    void usCoins() {
        assertEquals(292, CoinChangeCombinations.countWays(new int[] {1, 5, 10, 25, 50}, 100));
    }

    @Test
    void largeCountNeedsLong() {
        int[] coins = new int[200];
        for (int i = 0; i < coins.length; i++) {
            coins[i] = i + 1;
        }
        assertEquals(3972999029388L, CoinChangeCombinations.countWays(coins, 200));
    }
}
