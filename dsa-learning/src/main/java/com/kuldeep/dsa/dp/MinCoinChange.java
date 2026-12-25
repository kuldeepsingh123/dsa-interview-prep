package com.kuldeep.dsa.dp;

/**
 * Coin Change (LeetCode 322, Medium)
 *
 * Given coin denominations (unlimited supply of each) and an amount, return the FEWEST number
 * of coins needed to make the amount, or -1 if it cannot be made.
 *
 * Example 1:
 *   Input:  coins = [1, 2, 5], amount = 11
 *   Output: 3   (5 + 5 + 1)
 * Example 2:
 *   Input:  coins = [2], amount = 3
 *   Output: -1
 * Example 3:
 *   Input:  coins = [1, 3, 4], amount = 6
 *   Output: 2   (3 + 3)
 *
 * Constraints:
 *   - 0 <= amount <= 10^4; 1 <= coins[i] <= 2^31 - 1.
 *   - A negative amount or any coin <= 0 throws IllegalArgumentException (even when amount is 0).
 *   - amount == 0 returns 0 (even if coins is null).
 *   - null or empty coins with amount > 0 returns -1.
 */
public final class MinCoinChange {

    private MinCoinChange() {
    }

    public static int coinChange(int[] coins, int amount) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
