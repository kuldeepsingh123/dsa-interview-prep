package com.kuldeep.dsa.dp;

/**
 * Problem: Count the number of ordered ways to make an amount from coins with unlimited
 *          supply, where ORDER MATTERS (1+2 and 2+1 are different). (LeetCode 377, Combination Sum IV)
 * Example: coins [1, 2, 3], amount 4 -> 7
 *          (1111, 112, 121, 211, 22, 13, 31)
 * Pattern: Dynamic programming (counting sequences)
 * Approach:
 *  - ways[a] = number of ordered sequences that sum to a; ways[0] = 1.
 *  - OUTER loop over amounts, INNER loop over coins: for each amount, any coin can be
 *    the LAST step, so ways[a] = sum of ways[a - coin].
 *  - This is the same recurrence as "climbing stairs with steps of size coins[]".
 *  - Uses long; the counts grow exponentially with the amount.
 * Time: O(amount * coins) | Space: O(amount)
 */
public final class CoinChangePermutations {

    private CoinChangePermutations() {
    }

    /** Optimal: 1D DP, amounts in the outer loop. */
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
        }
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    ways[a] += ways[a - coin];
                }
            }
        }
        return ways[amount];
    }

    /** Brute force recursion without a start index (permutations). Exponential. */
    public static long countWaysRecursive(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
        if (coins == null) {
            return amount == 0 ? 1 : 0;
        }
        return recurse(coins, amount);
    }

    private static long recurse(int[] coins, int remaining) {
        if (remaining == 0) {
            return 1;
        }
        if (remaining < 0) {
            return 0;
        }
        long count = 0;
        for (int coin : coins) {
            count += recurse(coins, remaining - coin);
        }
        return count;
    }
}
