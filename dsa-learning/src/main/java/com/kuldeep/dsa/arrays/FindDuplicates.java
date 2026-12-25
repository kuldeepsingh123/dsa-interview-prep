package com.kuldeep.dsa.arrays;

import java.util.List;

/**
 * Find Duplicates in an Array (variant of LeetCode 442, Medium)
 *
 * Given an integer array nums, return every value that appears more than once.
 * Report each duplicate value once, in the order in which its SECOND occurrence appears.
 * Unlike LeetCode 442, values are not limited to the range [1, n].
 *
 * Example 1:
 *   Input:  nums = [4, 3, 2, 7, 8, 2, 3, 1]
 *   Output: [2, 3]
 * Example 2:
 *   Input:  nums = [5, 5, 5, 5]
 *   Output: [5]
 * Example 3:
 *   Input:  nums = [-1, 0, -1, 0, 9]
 *   Output: [-1, 0]
 *
 * Constraints:
 *   - Values may be negative or zero.
 *   - A null array, an empty array, or an array with no duplicates returns an empty list.
 */
public final class FindDuplicates {

    private FindDuplicates() {
    }

    public static List<Integer> findDuplicates(int[] nums) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /**
     * Brute force: compare each element with every later element. Expected O(n^2) time.
     * Return each duplicate once, in order of its FIRST occurrence.
     */
    public static List<Integer> findDuplicatesBruteForce(int[] nums) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
