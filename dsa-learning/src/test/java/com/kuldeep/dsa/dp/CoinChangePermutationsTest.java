package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("377. Combination Sum IV (Medium)")
class CoinChangePermutationsTest {

    @Test
    @DisplayName("coins [1,2,3], amount 4 -> 7")
    void example1() {
        assertEquals(7, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 4));
    }

    @Test
    @DisplayName("coins [9], amount 3 -> 0 (impossible)")
    void example2() {
        assertEquals(0, CoinChangePermutations.countWays(new int[] {9}, 3));
    }

    @Test
    @DisplayName("amount 0 -> 1 (the empty sequence)")
    void zeroAmount() {
        assertEquals(1, CoinChangePermutations.countWays(new int[] {1, 2}, 0));
    }

    @Test
    @DisplayName("single coin [3]: amount 9 -> 1, amount 10 -> 0")
    void singleCoin() {
        assertEquals(1, CoinChangePermutations.countWays(new int[] {3}, 9));
        assertEquals(0, CoinChangePermutations.countWays(new int[] {3}, 10));
    }

    @Test
    @DisplayName("coins [1,2,3], amount 5 -> 13 (5 if order did not matter)")
    void orderMatters() {
        assertEquals(13, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    @DisplayName("coins [1,2], amount 10 -> 89 (climbing stairs = F(11))")
    void stepsOfOneAndTwoAreFibonacci() {
        assertEquals(89, CoinChangePermutations.countWays(new int[] {1, 2}, 10));
    }

    @Test
    @DisplayName("coins [1,2], amount 60 -> 2504730781961 (needs long)")
    void largeCountNeedsLong() {
        assertEquals(2504730781961L, CoinChangePermutations.countWays(new int[] {1, 2}, 60));
    }
}
