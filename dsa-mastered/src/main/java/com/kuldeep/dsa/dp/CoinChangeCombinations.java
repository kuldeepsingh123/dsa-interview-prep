package com.kuldeep.dsa.dp;

/**
 * Problem: Count the number of ways to make an amount from coins with unlimited supply,
 *          where ORDER DOES NOT MATTER (1+2 and 2+1 are the same way). (LeetCode 518)
 * Example: coins [1, 2, 5], amount 5 -> 4  (5, 2+2+1, 2+1+1+1, 1+1+1+1+1)
 * Pattern: Dynamic programming (unbounded knapsack, counting)
 * Approach:
 *  - ways[a] = number of combinations that make amount a; ways[0] = 1 (use no coins).
 *  - OUTER loop over coins, INNER loop over amounts: each coin is "introduced" once,
 *    so a combination is always built in coin order and never counted twice.
 *  - ways[a] += ways[a - coin].
 *  - Swap the loops -> CoinChangePermutations.
 *  - Counts can grow fast, so long is used; Math.addExact makes an overflowing count throw
 *    ArithmeticException instead of silently wrapping.
 * Edge cases: amount < 0 or any coin <= 0 -> IllegalArgumentException (checked before any
 *    recursion, so a 0 coin cannot recurse forever); null coins -> 1 way for amount 0, else 0.
 * Time: O(coins * amount) | Space: O(amount)
 */
public final class CoinChangeCombinations {

    private CoinChangeCombinations() {
    }

    /** Optimal: 1D DP, coins in the outer loop. */
    public static long countWays(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        long[] ways = new long[amount + 1];
        ways[0] = 1;
        if (coins == null) {
            return ways[amount];
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("coins must be positive");
            }
            for (int a = coin; a <= amount; a++) {
                ways[a] = Math.addExact(ways[a], ways[a - coin]);
            }
        }
        return ways[amount];
    }

    /** Brute force recursion with a start index (combinations). Exponential. */
    public static long countWaysRecursive(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        if (coins == null) {
            return amount == 0 ? 1 : 0;
        }
        requirePositive(coins);
        return recurse(coins, amount, 0);
    }

    private static void requirePositive(int[] coins) {
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("coins must be positive");
            }
        }
    }

    private static long recurse(int[] coins, int remaining, int start) {
        if (remaining == 0) {
            return 1;
        }
        if (remaining < 0) {
            return 0;
        }
        long count = 0;
        for (int i = start; i < coins.length; i++) {
            count = Math.addExact(count, recurse(coins, remaining - coins[i], i)); // i: reuse allowed
        }
        return count;
    }
}
