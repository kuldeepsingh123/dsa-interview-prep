package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CoinChangePermutations (LC 377)")
class CoinChangePermutationsTest {

    @Test
    @DisplayName("[1,2,3]: amount 4 -> 7, amount 5 -> 13 (order matters)")
    void classicExample() {
        assertEquals(7, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 4));
        assertEquals(13, CoinChangePermutations.countWays(new int[] {1, 2, 3}, 5));
    }

    @Test
    @DisplayName("[1,2], amount 10 -> 89 (climbing stairs = Fibonacci)")
    void stepsOfOneAndTwoAreFibonacci() {
        // Climbing stairs: ways(10) = F(11) = 89.
        assertEquals(89L, CoinChangePermutations.countWays(new int[] {1, 2}, 10));
    }

    @Test
    @DisplayName("impossible [9], 3 -> 0; amount 0 -> 1 (even with null coins)")
    void impossibleAndZeroAmount() {
        assertEquals(0, CoinChangePermutations.countWays(new int[] {9}, 3));
        assertEquals(1, CoinChangePermutations.countWays(new int[] {1, 2}, 0));
        assertEquals(1, CoinChangePermutations.countWays(null, 0));
    }

    @Test
    @DisplayName("[1,2], amount 60 -> 2504730781961 (needs long)")
    void largeCountUsesLong() {
        // ways(60) with steps {1,2} = F(61) = 2504730781961 (> Integer.MAX_VALUE).
        assertEquals(2504730781961L, CoinChangePermutations.countWays(new int[] {1, 2}, 60));
    }

    @Test
    @DisplayName("negative amount or coin <= 0 -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> CoinChangePermutations.countWays(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> CoinChangePermutations.countWays(new int[] {-2}, 3));
        assertThrows(IllegalArgumentException.class, () -> CoinChangePermutations.countWays(new int[] {0}, 3));
    }

    @Test
    @DisplayName("[1,2], amount 91 -> 7540113804746346429; amount 92 -> ArithmeticException (overflow)")
    void overflowThrowsInsteadOfWrapping() {
        // Steps {1, 2}: ways(91) = F(92) fits in a long, ways(92) = F(93) does not.
        assertEquals(7540113804746346429L, CoinChangePermutations.countWays(new int[] {1, 2}, 91));
        assertThrows(ArithmeticException.class, () -> CoinChangePermutations.countWays(new int[] {1, 2}, 92));
    }

}
