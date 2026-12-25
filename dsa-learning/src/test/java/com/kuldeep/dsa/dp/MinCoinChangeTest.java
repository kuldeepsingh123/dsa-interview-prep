package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MinCoinChange (LC 322)")
class MinCoinChangeTest {

    @Test
    @DisplayName("[1,2,5], amount 11 -> 3")
    void classicExample() {
        assertEquals(3, MinCoinChange.coinChange(new int[] {1, 2, 5}, 11));
    }

    @Test
    @DisplayName("[1,3,4], amount 6 -> 2 (3+3; greedy would give 3)")
    void greedyWouldFail() {
        // Greedy picks 4 + 1 + 1 = 3 coins; optimal is 3 + 3 = 2 coins.
        assertEquals(2, MinCoinChange.coinChange(new int[] {1, 3, 4}, 6));
    }

    @Test
    @DisplayName("[2], amount 3 -> -1; empty or null coins -> -1")
    void impossibleAmount() {
        assertEquals(-1, MinCoinChange.coinChange(new int[] {2}, 3));
        assertEquals(-1, MinCoinChange.coinChange(new int[0], 3));
        assertEquals(-1, MinCoinChange.coinChange(null, 3));
    }

    @Test
    @DisplayName("amount 0 -> 0; [186,419,83,408], amount 6249 -> 20")
    void zeroAmountAndLargeAmount() {
        assertEquals(0, MinCoinChange.coinChange(new int[] {1}, 0));
        assertEquals(0, MinCoinChange.coinChange(null, 0));
        assertEquals(20, MinCoinChange.coinChange(new int[] {186, 419, 83, 408}, 6249));
    }

    @Test
    @DisplayName("negative amount -> IllegalArgumentException")
    void negativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {1}, -1));
    }

    @Test
    @DisplayName("coin <= 0 ([0], [-1], [1,0], even with amount 0) -> IllegalArgumentException")
    void nonPositiveCoinsThrow() {
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {0}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {-1}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {1, 0}, 3));
        assertThrows(IllegalArgumentException.class, () -> MinCoinChange.coinChange(new int[] {0}, 0));
    }

}
