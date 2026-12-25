package com.kuldeep.dsa.dp;

/**
 * 0/1 Knapsack (classic; no direct LeetCode equivalent)
 *
 * Given item weights, item values and a bag capacity, choose a subset of items (each item at
 * most once) whose total weight is <= capacity and whose total value is as large as possible.
 * Return that value.
 *
 * Example 1:
 *   Input:  weights = [1, 3, 4, 5], values = [1, 4, 5, 7], capacity = 7
 *   Output: 9   (weights 3 + 4)
 * Example 2:
 *   Input:  weights = [10, 20, 30], values = [60, 100, 120], capacity = 50
 *   Output: 220
 * Example 3:
 *   Input:  weights = [1], values = [10], capacity = 3
 *   Output: 10   (the item can be used only once)
 *
 * Constraints:
 *   - 0 <= capacity <= 10^4; 0 <= items <= 100.
 *   - Throw IllegalArgumentException if either array is null, the lengths differ,
 *     capacity < 0, or any weight <= 0.
 */
public final class Knapsack {

    private Knapsack() {
    }

    public static int maxValue(int[] weights, int[] values, int capacity) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
