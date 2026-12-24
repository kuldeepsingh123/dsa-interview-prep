package com.kuldeep.dsa.arrays;

/**
 * Problem: Return an array where answer[i] is the product of all elements except nums[i],
 *          without using division, in O(n). (LeetCode 238)
 * Example: [1, 2, 3, 4] -> [24, 12, 8, 6]
 * Pattern: Prefix / suffix products
 * Approach:
 *  - answer[i] = (product of everything left of i) * (product of everything right of i).
 *  - First pass (left to right): store the running left product in answer[i].
 *  - Second pass (right to left): multiply answer[i] by a running right product.
 *  - No division, so zeros are handled naturally.
 * Time: O(n) | Space: O(1) extra (the output array does not count)
 */
public final class ProductExceptSelf {

    private ProductExceptSelf() {
    }

    /** Optimal: two passes with prefix and suffix products. */
    public static int[] productExceptSelf(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }
        int n = nums.length;
        int[] answer = new int[n];

        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = leftProduct;
            leftProduct *= nums[i];
        }

        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= rightProduct;
            rightProduct *= nums[i];
        }
        return answer;
    }

    /** Brute force: for each index, multiply all other elements. O(n^2). */
    public static int[] productExceptSelfBruteForce(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    product *= nums[j];
                }
            }
            answer[i] = product;
        }
        return answer;
    }
}
