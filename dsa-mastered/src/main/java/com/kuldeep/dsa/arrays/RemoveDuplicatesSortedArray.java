package com.kuldeep.dsa.arrays;

/**
 * Problem: Given a sorted array, remove duplicates in place so each value appears once.
 *          Return k, the number of unique values; the first k slots hold them in order. (LeetCode 26)
 * Example: [0,0,1,1,1,2,2,3,3,4] -> k = 5, array starts with [0,1,2,3,4]
 * Pattern: Two pointers (slow writer / fast reader)
 * Approach:
 *  - Because the array is sorted, duplicates are always adjacent.
 *  - 'write' marks where the next unique value goes; 'read' scans every element.
 *  - When nums[read] differs from the last written value, copy it to nums[write] and advance.
 * Time: O(n) | Space: O(1)
 */
public final class RemoveDuplicatesSortedArray {

    private RemoveDuplicatesSortedArray() {
    }

    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int write = 1; // nums[0] is always unique
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }
        return write;
    }
}
