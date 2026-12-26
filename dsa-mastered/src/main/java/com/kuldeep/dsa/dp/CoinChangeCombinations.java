package com.kuldeep.dsa.dp;

/**
 * 518. Coin Change II (Medium): https://leetcode.com/problems/coin-change-ii/
 *
 * Given coin denominations and an amount, return the number of combinations that make up
 * that amount (0 if none). You have an infinite number of each coin. Order does not matter:
 * 1 + 2 and 2 + 1 are the same combination.
 *
 * Example 1: Input: coins = [1,2,5], amount = 5  Output: 4
 *            Explanation: 5 = 5 = 2 + 2 + 1 = 2 + 1 + 1 + 1 = 1 + 1 + 1 + 1 + 1
 * Example 2: Input: coins = [2], amount = 3  Output: 0
 * Example 3: Input: coins = [10], amount = 10  Output: 1
 *
 * Constraints: 1 <= coins.length <= 300; 1 <= coins[i] <= 5000; all coins are distinct;
 *              0 <= amount <= 5000. Returns a long (LeetCode's answers fit in an int).
 *
 * Approach: Unbounded DP. ways[a] = combinations that make a, ways[0] = 1 (use no coins).
 * Coins in the OUTER loop, so each combination is built in coin order and counted once.
 * Time: O(coins * amount)  Space: O(amount)
 */
public final class CoinChangeCombinations {

    private CoinChangeCombinations() {
    }

    public static long countWays(int[] coins, int amount) {
        long[] ways = new long[amount + 1];
        ways[0] = 1;
        for (int coin : coins) { // coins in the outer loop -> combinations, not permutations
            for (int a = coin; a <= amount; a++) {
                ways[a] += ways[a - coin];
            }
        }
        return ways[amount];
    }
}
