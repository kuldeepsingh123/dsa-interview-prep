package com.kuldeep.dsa.dp;

/**
 * Problem: 0/1 Knapsack. Given item weights and values and a bag capacity, choose a
 *          subset (each item at most once) with total weight <= capacity and maximum value.
 * Example: weights [1, 3, 4, 5], values [1, 4, 5, 7], capacity 7 -> 9 (items of weight 3 + 4)
 * Pattern: Dynamic programming (take / skip)
 * Approach:
 *  - dp[w] = best value achievable with capacity w using the items processed so far.
 *  - For each item, either skip it (dp[w]) or take it (value + dp[w - weight]).
 *  - Loop capacity from HIGH to LOW so each item is used at most once
 *    (looping low to high would turn this into the unbounded knapsack).
 *  - The 2D table version and plain recursion are kept for explanation.
 * Time: O(n * W) | Space: O(W)
 */
public final class Knapsack {

    private Knapsack() {
    }

    /** Optimal: 1D DP, capacity iterated backwards. */
    public static int maxValue(int[] weights, int[] values, int capacity) {
        validate(weights, values, capacity);
        int[] dp = new int[capacity + 1];
        for (int item = 0; item < weights.length; item++) {
            for (int w = capacity; w >= weights[item]; w--) {
                dp[w] = Math.max(dp[w], values[item] + dp[w - weights[item]]);
            }
        }
        return dp[capacity];
    }

    /** 2D DP table: dp[i][w] = best value using the first i items with capacity w. */
    public static int maxValue2D(int[] weights, int[] values, int capacity) {
        validate(weights, values, capacity);
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            int weight = weights[i - 1];
            int value = values[i - 1];
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w]; // skip item
                if (weight <= w) {
                    dp[i][w] = Math.max(dp[i][w], value + dp[i - 1][w - weight]); // take item
                }
            }
        }
        return dp[n][capacity];
    }

    /** Brute force recursion: try take/skip for every item. O(2^n). */
    public static int maxValueRecursive(int[] weights, int[] values, int capacity) {
        validate(weights, values, capacity);
        return recurse(weights, values, capacity, weights.length - 1);
    }

    private static int recurse(int[] weights, int[] values, int capacity, int index) {
        if (index < 0 || capacity == 0) {
            return 0;
        }
        int skip = recurse(weights, values, capacity, index - 1);
        if (weights[index] > capacity) {
            return skip;
        }
        int take = values[index] + recurse(weights, values, capacity - weights[index], index - 1);
        return Math.max(skip, take);
    }

    private static void validate(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null || weights.length != values.length) {
            throw new IllegalArgumentException("weights and values must be non-null and the same length");
        }
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must not be negative");
        }
        for (int weight : weights) {
            if (weight <= 0) {
                throw new IllegalArgumentException("weights must be positive");
            }
        }
    }
}
