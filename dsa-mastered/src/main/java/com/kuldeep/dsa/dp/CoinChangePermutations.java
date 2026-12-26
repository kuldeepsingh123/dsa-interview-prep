package com.kuldeep.dsa.dp;

/**
 * 377. Combination Sum IV (Medium): https://leetcode.com/problems/combination-sum-iv/
 *
 * Given distinct coin values (LeetCode: nums) and an amount (LeetCode: target), return the
 * number of ORDERED sequences of coins that sum to the amount. Each coin can be used any
 * number of times, and 1 + 2 and 2 + 1 count as different sequences.
 *
 * Example 1: Input: coins = [1,2,3], amount = 4  Output: 7
 *            Explanation: (1,1,1,1) (1,1,2) (1,2,1) (1,3) (2,1,1) (2,2) (3,1)
 * Example 2: Input: coins = [9], amount = 3  Output: 0
 *
 * Constraints: 1 <= coins.length <= 200; 1 <= coins[i] <= 1000; all coins are distinct;
 *              1 <= amount <= 1000. Returns a long (LeetCode's answers fit in an int).
 *
 * Approach: DP. ways[a] = ordered sequences that sum to a, ways[0] = 1. Amounts in the OUTER
 * loop: any coin can be the LAST step, so ways[a] = sum of ways[a - coin].
 * Time: O(amount * coins)  Space: O(amount)
 */
public final class CoinChangePermutations {

    private CoinChangePermutations() {
    }

    public static long countWays(int[] coins, int amount) {
        long[] ways = new long[amount + 1];
        ways[0] = 1;
        for (int a = 1; a <= amount; a++) { // amounts in the outer loop -> order matters
            for (int coin : coins) {
                if (coin <= a) {
                    ways[a] += ways[a - coin];
                }
            }
        }
        return ways[amount];
    }
}
