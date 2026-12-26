package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CoinChangePermutationsTest {

    @Test
    void example1() {
        assertEquals(7, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 4));
    }

    @Test
    void example2() {
        assertEquals(0, CoinChangePermutations.countWays(new int[] {9}, 3));
    }

    @Test
    void zeroAmount() {
        assertEquals(1, CoinChangePermutations.countWays(new int[] {1, 2}, 0));
    }

    @Test
    void singleCoin() {
        assertEquals(1, CoinChangePermutations.countWays(new int[] {3}, 9));
        assertEquals(0, CoinChangePermutations.countWays(new int[] {3}, 10));
    }

    @Test
    void orderMatters() {
        assertEquals(13, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    void stepsOfOneAndTwoAreFibonacci() {
        assertEquals(89, CoinChangePermutations.countWays(new int[] {1, 2}, 10));
    }

    @Test
    void largeCountNeedsLong() {
        assertEquals(2504730781961L, CoinChangePermutations.countWays(new int[] {1, 2}, 60));
    }
}
