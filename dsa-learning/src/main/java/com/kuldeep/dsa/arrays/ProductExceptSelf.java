package com.kuldeep.dsa.arrays;

import java.util.Arrays;

/**
 * Product of Array Except Self (LeetCode 238, Medium)
 *
 * Return an array answer where answer[i] is the product of every element of nums except
 * nums[i]. Do not use division. Must run in O(n) time.
 *
 * Example 1:
 *   Input:  nums = [1, 2, 3, 4]
 *   Output: [24, 12, 8, 6]
 * Example 2:
 *   Input:  nums = [-1, 1, 0, -3, 3]
 *   Output: [0, 0, 9, 0, 0]
 * Example 3:
 *   Input:  nums = [7]
 *   Output: [1]
 *
 * Constraints:
 *   - -30 <= nums[i] <= 30; every product fits in an int.
 *   - A null or empty array returns an empty array.
 */
public final class ProductExceptSelf {

    private ProductExceptSelf() {
    }

    public static int[] productExceptSelf(int[] nums) {
        if(nums == null || nums.length ==0){
            return new int[0];
        }

        int[] output = new int[nums.length];
        int prefix = 1;
        System.out.println("nums = " + Arrays.toString(output));
        for(int i=0; i < nums.length; i++){
            output[i] = prefix;
            prefix = prefix * nums[i];
        }
        System.out.println("prefix = " + Arrays.toString(output));

        int suffix = 1;
        for(int i = nums.length-1; i >=0; i--){
            output[i] = output[i] * suffix;
            suffix = suffix * nums[i];
        }
        System.out.println("output = " + Arrays.toString(output));

        return output;
    }
}
