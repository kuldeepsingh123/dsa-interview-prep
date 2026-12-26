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
 */
public final class Knapsack {

    private Knapsack() {
    }

    public static int maxValue(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity+1];

        for(int item=0; item < weights.length; item++){
            for(int w = capacity; w >= weights[item]; w--){
                dp[w] = Math.max(dp[w], values[item] + dp[w - weights[item]]);
            }
        }
        return dp[capacity];
    }

    public static int maxValue2D(int[] weights, int[] values, int capacity) {
        int[][] dp = new int[weights.length + 1][capacity + 1];

        for(int item=1; item <= weights.length; item++){
            for(int w = 0; w <= capacity; w++){
                dp[item][w] = dp[item -1][w];
                if(w >= weights[item-1]){
                    dp[item][w] = Math.max(dp[item][w], values[item-1] + dp[item-1][w - weights[item-1]]);
                }
            }
        }

        return dp[weights.length][capacity];
    }
}
