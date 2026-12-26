package com.kuldeep.dsa.arrays;

/**
 * Remove Duplicates from Sorted Array (LeetCode 26, Easy)
 *
 * Given an array sorted in non-decreasing order, remove the duplicates IN PLACE so each value
 * appears once, keeping the original order. Return k, the number of unique values; the first k
 * slots of nums must hold them. What is left beyond index k - 1 does not matter.
 *
 * Example 1:
 *   Input:  nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
 *   Output: 5, nums starts with [0, 1, 2, 3, 4]
 * Example 2:
 *   Input:  nums = [-3, -3, -1, 0, 0]
 *   Output: 3, nums starts with [-3, -1, 0]
 * Example 3:
 *   Input:  nums = [7, 7, 7]
 *   Output: 1
 *
 * Constraints:
 *   - Do not allocate another array.
 *   - A null or empty array returns 0.
 */
public final class RemoveDuplicatesSortedArray {

    private RemoveDuplicatesSortedArray() {
    }

    public static int removeDuplicates(int[] nums) {
        if(nums == null || nums.length == 0){
            return 0;
        }

        int index = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[index] != nums[i]){
                nums[++index] = nums[i];
            }
        }

        return index +1;
    }
}
