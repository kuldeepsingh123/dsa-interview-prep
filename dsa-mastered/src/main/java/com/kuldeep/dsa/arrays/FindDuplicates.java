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
 *
 * Note:-
 * The HashSet version is better. It's the one to write in an interview, and you can mention the brute-force version as your starting point.
 * 	                HashSet (optimal)	                Brute force
 * Time	            O(n), one pass	                    O(n²), nested loops (worse once you add duplicates.contains())
 * Space	        O(n) for the sets	                O(1) extra, apart from the result
 * n = 100,000	    about 100k operations, instant	    about 5 billion comparisons, times out on Codility
 *
 * Why it's fast: seen.add(num) returns false if the number is already present, so detection costs O(1) per element. LinkedHashSet records each duplicate once and keeps insertion order.
 *
 * An order difference most people miss: the two methods can return different orders.
 * 1- [2, 1, 1, 2] → HashSet gives [1, 2] (order of the second occurrence). Brute force gives [2, 1] (order of the first occurrence).
 * 2- If the interviewer cares about order, say this out loud. It shows attention to detail.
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
