package com.kuldeep.dsa.backtracking;

import java.util.List;

/**
 * Permutations (LeetCode 46, Medium) and Permutations II (LeetCode 47, Medium)
 *
 * Implement three methods:
 *   - permute: all permutations of an array of DISTINCT integers.
 *   - permuteUnique: all UNIQUE permutations of an array that may contain duplicates,
 *     in lexicographic order.
 *   - permutations: all unique permutations of the characters of a string, sorted.
 *
 * Example 1:
 *   Input:  permute([1, 2, 3])
 *   Output: [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
 *           (order: build each permutation by picking elements in their input order)
 * Example 2:
 *   Input:  permuteUnique([1, 2, 1])
 *   Output: [[1,1,2], [1,2,1], [2,1,1]]
 * Example 3:
 *   Input:  permutations("aba")
 *   Output: ["aab", "aba", "baa"]
 *
 * Constraints:
 *   - 0 <= length <= 8.
 *   - permute / permuteUnique: null or empty input returns an empty list.
 *   - permutations: "" returns [""]; null returns an empty list.
 */
public final class Permutation {

    private Permutation() {
    }

    /** All permutations of distinct integers. */
    public static List<List<Integer>> permute(int[] nums) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Unique permutations when duplicates exist, in lexicographic order. */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Unique permutations of the characters, sorted. */
    public static List<String> permutations(String text) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
