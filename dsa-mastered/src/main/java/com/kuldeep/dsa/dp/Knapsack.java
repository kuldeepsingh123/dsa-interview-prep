package com.kuldeep.dsa.dp;

/**
 * Classic: 0/1 Knapsack (Medium)
 *
 * Given n items with weights[i] and values[i], and a knapsack of the given capacity, return
 * the maximum total value of items whose total weight is <= capacity. Each item can be
 * taken at most once (0/1: take it or leave it).
 *
 * Example 1: Input: weights = [1,3,4,5], values = [1,4,5,7], capacity = 7  Output: 9
 *            Explanation: take the items of weight 3 and 4 (values 4 + 5)
 * Example 2: Input: weights = [10,20,30], values = [60,100,120], capacity = 50  Output: 220
 *            Explanation: take the items of weight 20 and 30 (values 100 + 120)
 *
 * Constraints: weights.length == values.length; 0 <= n <= 100; 1 <= weights[i] <= 1000;
 *              0 <= values[i] <= 1000; 0 <= capacity <= 1000
 *
 * Approach: DP over items. dp[w] = best value with capacity w; for each item, take it
 * (value + dp[w - weight]) or skip it (dp[w]). maxValue2D keeps the full table
 * dp[i][w] (first i items, capacity w), which is easier to explain first.
 * Time: O(n * capacity)  Space: O(capacity) for maxValue, O(n * capacity) for maxValue2D
 */
public final class Knapsack {

    private Knapsack() {
    }

    public static int maxValue(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int item = 0; item < weights.length; item++) {
            // iterate capacity backwards so each item is used at most once
            for (int w = capacity; w >= weights[item]; w--) {
                dp[w] = Math.max(dp[w], values[item] + dp[w - weights[item]]);
            }
        }
        return dp[capacity];
    }

    public static int maxValue2D(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1]; // row 0 = no items -> value 0
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w]; // skip item i - 1
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], values[i - 1] + dp[i - 1][w - weights[i - 1]]);
                }
            }
        }
        return dp[n][capacity];
    }
}
