package com.kuldeep.dsa.dp;

/**
 * Coin Change, Order Matters (counting version of LeetCode 377, Medium)
 *
 * Given coin denominations (unlimited supply of each) and an amount, return the number of
 * ORDERED sequences of coins that sum to the amount: 1+2 and 2+1 are different.
 *
 * Example 1:
 *   Input:  coins = [1, 2, 3], amount = 4
 *   Output: 7   (1111, 112, 121, 211, 22, 13, 31)
 * Example 2:
 *   Input:  coins = [9], amount = 3
 *   Output: 0
 * Example 3:
 *   Input:  coins = [1, 2], amount = 60
 *   Output: 2504730781961   (does not fit in an int)
 *
 * Constraints:
 *   - Return a long.
 *   - amount == 0 returns 1, even if coins is null.
 *   - A negative amount or any coin <= 0 throws IllegalArgumentException.
 *   - If a count overflows a long, throw ArithmeticException (do not let it wrap around).
 */
public final class CoinChangePermutations {

    private CoinChangePermutations() {
    }

    public static long countWays(int[] coins, int amount) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
