package com.kuldeep.dsa.dp;

import java.util.Arrays;

/**
 * 322. Coin Change (Medium): https://leetcode.com/problems/coin-change/
 *
 * Given coin denominations and an amount, return the fewest number of coins needed to make
 * up that amount, or -1 if it cannot be made. You have an infinite number of each coin.
 *
 * Example 1: Input: coins = [1,2,5], amount = 11  Output: 3  Explanation: 11 = 5 + 5 + 1
 * Example 2: Input: coins = [2], amount = 3  Output: -1
 * Example 3: Input: coins = [1], amount = 0  Output: 0
 *
 * Constraints: 1 <= coins.length <= 12; 1 <= coins[i] <= 2^31 - 1; 0 <= amount <= 10^4
 *
 * Approach: Unbounded DP. dp[a] = fewest coins for amount a, dp[0] = 0; for every coin c <= a,
 * dp[a] = min(dp[a], dp[a - c] + 1). Greedy (largest coin first) fails, e.g. [1,3,4], 6.
 * Time: O(amount * coins)  Space: O(amount)
 */
public final class MinCoinChange {

    private MinCoinChange() {
    }

    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // "infinity": more coins than any real answer
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
