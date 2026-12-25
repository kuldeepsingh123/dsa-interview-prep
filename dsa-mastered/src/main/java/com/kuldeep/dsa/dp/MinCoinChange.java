package com.kuldeep.dsa.dp;

import java.util.Arrays;

/**
 * Problem: Given coin denominations (unlimited supply) and an amount, return the fewest
 *          coins needed to make the amount, or -1 if it cannot be made. (LeetCode 322)
 * Example: coins [1, 2, 5], amount 11 -> 3 (5 + 5 + 1) ; coins [2], amount 3 -> -1
 * Pattern: Dynamic programming (unbounded, bottom-up)
 * Approach:
 *  - dp[a] = fewest coins to make amount a; dp[0] = 0.
 *  - Fill dp[1..amount] with "infinity" (amount + 1 is safely larger than any answer).
 *  - For each amount a and each coin c <= a: dp[a] = min(dp[a], dp[a - c] + 1).
 *  - Greedy (largest coin first) is WRONG in general, e.g. coins [1,3,4], amount 6.
 * Edge cases: amount < 0 or any coin <= 0 -> IllegalArgumentException (same rule as the other
 *    dp classes; checked even when amount is 0); amount 0 -> 0; null or empty coins -> -1.
 * Time: O(amount * coins) | Space: O(amount)
 */
public final class MinCoinChange {

    private MinCoinChange() {
    }

    /** Optimal: bottom-up DP. */
    public static int coinChange(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        requirePositive(coins);
        if (amount == 0) {
            return 0;
        }
        if (coins == null || coins.length == 0) {
            return -1;
        }
        int impossible = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, impossible);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a && dp[a - coin] != impossible) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] == impossible ? -1 : dp[amount];
    }

    /** Brute force recursion: try every coin at every step. Exponential. */
    public static int coinChangeRecursive(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        requirePositive(coins);
        if (coins == null) {
            return amount == 0 ? 0 : -1;
        }
        int result = recurse(coins, amount);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private static int recurse(int[] coins, int remaining) {
        if (remaining == 0) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin <= remaining) {
                int sub = recurse(coins, remaining - coin);
                if (sub != Integer.MAX_VALUE) {
                    best = Math.min(best, sub + 1);
                }
            }
        }
        return best;
    }

    /** null is allowed (no coins); otherwise every coin must be positive. */
    private static void requirePositive(int[] coins) {
        if (coins == null) {
            return;
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("coins must be positive");
            }
        }
    }
}
