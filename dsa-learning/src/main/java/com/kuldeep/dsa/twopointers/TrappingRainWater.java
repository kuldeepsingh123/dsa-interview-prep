package com.kuldeep.dsa.twopointers;

/**
 * Trapping Rain Water (LeetCode 42, Hard)
 *
 * Given n non-negative bar heights, each bar 1 unit wide, compute how much water is trapped
 * between the bars after raining.
 *
 * Example 1:
 *   Input:  [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 *   Output: 6
 * Example 2:
 *   Input:  [4, 2, 0, 3, 2, 5]
 *   Output: 9
 * Example 3:
 *   Input:  [1, 2, 3, 4]
 *   Output: 0
 *
 * Constraints:
 *   - 0 <= height[i] <= Integer.MAX_VALUE. The total can exceed the int range: return a long.
 *   - null or fewer than 3 bars returns 0.
 */
public final class TrappingRainWater {

    private TrappingRainWater() {
    }

    public static long trap(int[] height) {
        if(height == null || height.length < 3){
            return 0;
        }

        int left = 0;
        int right = height.length -1;
        int leftMax =0 ;
        int rightMax = 0;
        long trappedWater =0;

        while(left <= right){
            if(height[left] < height[right]){
                leftMax = Math.max(leftMax, height[left]);
                trappedWater +=(long) leftMax - height[left];
                left++;
            } else{
                rightMax = Math.max(rightMax, height[right]);
                trappedWater +=(long) rightMax - height[right];
                right--;
            }
        }

        return trappedWater;
    }
}
