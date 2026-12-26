package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("322. Coin Change (Medium)")
class MinCoinChangeTest {

    @Test
    @DisplayName("coins [1,2,5], amount 11 -> 3 (5 + 5 + 1)")
    void example1() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {1, 2, 5}, 11));
    }

    @Test
    @DisplayName("coins [2], amount 3 -> -1 (impossible)")
    void example2() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {2}, 3));
    }

    @Test
    @DisplayName("coins [1], amount 0 -> 0")
    void example3() {
        assertEquals(0, MinCoinChange.coinChange(new int[] {1}, 0));
    }

    @Test
    @DisplayName("coins [1,3,4], amount 6 -> 2 (3 + 3; greedy 4 + 1 + 1 gives 3)")
    void greedyWouldFail() {
        assertEquals(2, MinCoinChange.coinChange(new int[] {1, 3, 4}, 6));
    }

    @Test
    @DisplayName("single coin [7]: amount 21 -> 3, amount 20 -> -1")
    void singleCoin() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {7}, 21));
        assertEquals(-1, MinCoinChange.coinChange(new int[] {7}, 20));
    }

    @Test
    @DisplayName("coin 2^31 - 1, amount 3 -> -1 (no overflow)")
    void hugeCoinDoesNotOverflow() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {Integer.MAX_VALUE}, 3));
    }

    @Test
    @DisplayName("coins [186,419,83,408], amount 6249 -> 20")
    void largeAmount() {
        assertEquals(20, MinCoinChange.coinChange(new int[] {186, 419, 83, 408}, 6249));
    }
}
