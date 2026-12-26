package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MinCoinChangeTest {

    @Test
    void example1() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {1, 2, 5}, 11));
    }

    @Test
    void example2() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {2}, 3));
    }

    @Test
    void example3() {
        assertEquals(0, MinCoinChange.coinChange(new int[] {1}, 0));
    }

    @Test
    void greedyWouldFail() {
        assertEquals(2, MinCoinChange.coinChange(new int[] {1, 3, 4}, 6));
    }

    @Test
    void singleCoin() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {7}, 21));
        assertEquals(-1, MinCoinChange.coinChange(new int[] {7}, 20));
    }

    @Test
    void hugeCoinDoesNotOverflow() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {Integer.MAX_VALUE}, 3));
    }

    @Test
    void largeAmount() {
        assertEquals(20, MinCoinChange.coinChange(new int[] {186, 419, 83, 408}, 6249));
    }
}
