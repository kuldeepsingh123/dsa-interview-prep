package com.kuldeep.dsa.twopointers;

/**
 * Problem: Given bar heights (width 1 each), compute how much rain water is trapped
 *          between the bars after it rains. (LeetCode 42)
 * Example: [0,1,0,2,1,0,1,3,2,1,2,1] -> 6
 * Pattern: Two pointers (converging) with running maxima
 * Approach:
 *  - Water above bar i = min(maxLeft, maxRight) - height[i].
 *  - Keep pointers at both ends plus the tallest bar seen from each side.
 *  - Move the side with the smaller max: its water level is decided by that max,
 *    because the other side is guaranteed to have something at least as tall.
 *  - Accumulate in long: the total can exceed Integer.MAX_VALUE for big inputs.
 * Time: O(n) | Space: O(1)
 */
public final class TrappingRainWater {

    private TrappingRainWater() {
    }

    /** Optimal: two pointers. */
    public static long trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int maxLeft = 0;
        int maxRight = 0;
        long water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                maxLeft = Math.max(maxLeft, height[left]);
                water += maxLeft - height[left];
                left++;
            } else {
                maxRight = Math.max(maxRight, height[right]);
                water += maxRight - height[right];
                right--;
            }
        }
        return water;
    }

    /** Brute force: for each bar, scan left and right for the tallest bars. O(n^2). */
    public static long trapBruteForce(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        long water = 0;
        for (int i = 0; i < height.length; i++) {
            int maxLeft = 0;
            for (int j = 0; j <= i; j++) {
                maxLeft = Math.max(maxLeft, height[j]);
            }
            int maxRight = 0;
            for (int j = i; j < height.length; j++) {
                maxRight = Math.max(maxRight, height[j]);
            }
            water += Math.min(maxLeft, maxRight) - height[i];
        }
        return water;
    }
}
