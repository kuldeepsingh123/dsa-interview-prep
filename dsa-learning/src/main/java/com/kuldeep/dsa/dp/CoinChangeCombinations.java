package com.kuldeep.dsa.dp;

/**
 * Coin Change II (LeetCode 518, Medium)
 *
 * Given coin denominations (unlimited supply of each) and an amount, return the number of
 * COMBINATIONS that make up the amount. Order does not matter: 1+2 and 2+1 are the same way.
 *
 * Example 1:
 *   Input:  coins = [1, 2, 5], amount = 5
 *   Output: 4   (5, 2+2+1, 2+1+1+1, 1+1+1+1+1)
 * Example 2:
 *   Input:  coins = [2], amount = 3
 *   Output: 0
 * Example 3:
 *   Input:  coins = [1, 5, 10, 25, 50], amount = 100
 *   Output: 292
 *
 * Constraints:
 *   - Return a long.
 *   - amount == 0 returns 1 (use no coins), even if coins is null.
 *   - null coins with amount > 0 returns 0.
 *   - A negative amount or any coin <= 0 throws IllegalArgumentException.
 *   - If a count overflows a long, throw ArithmeticException (do not let it wrap around).
 */
public final class CoinChangeCombinations {

    private CoinChangeCombinations() {
    }

    public static long countWays(int[] coins, int amount) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
