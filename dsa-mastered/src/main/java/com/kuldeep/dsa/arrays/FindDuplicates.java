package com.kuldeep.dsa.arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Problem: Given an integer array, return every value that appears more than once.
 *          Each duplicate is reported once, in the order its second occurrence is found.
 * Example: [4, 3, 2, 7, 8, 2, 3, 1] -> [2, 3]
 * Pattern: Hashing (seen-set)
 * Approach:
 *  - Walk the array once, keeping a set of values already seen.
 *  - If set.add(value) fails, the value is a duplicate.
 *  - Store duplicates in a LinkedHashSet so each is reported once, in order.
 *  - Brute force compares every pair (useful to explain why hashing wins).
 * Time: O(n) | Space: O(n)
 */
public final class FindDuplicates {

    private FindDuplicates() {
    }

    /** Optimal: one pass with a HashSet. */
    public static List<Integer> findDuplicates(int[] nums) {
        if (nums == null || nums.length < 2) {
            return new ArrayList<>();
        }
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        return new ArrayList<>(duplicates);
    }

    /**
     * Brute force: compare each element with every later element. O(n^2) time.
     * Reports duplicates in order of their FIRST occurrence.
     */
    public static List<Integer> findDuplicatesBruteForce(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();
        if (nums == null) {
            return duplicates;
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j] && !duplicates.contains(nums[i])) {
                    duplicates.add(nums[i]);
                    break;
                }
            }
        }
        return duplicates;
    }
}
