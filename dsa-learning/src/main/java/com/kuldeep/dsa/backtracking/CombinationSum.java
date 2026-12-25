package com.kuldeep.dsa.backtracking;

import java.util.List;

/**
 * Combination Sum (LeetCode 39, Medium)
 *
 * Given candidate integers and a target, return every unique combination of candidates that
 * sums to target. Each candidate may be used any number of times. Two combinations are the same
 * if they use the same numbers the same number of times (order does not matter).
 *
 * Output format: each combination in non-decreasing order, and the list of combinations in
 * lexicographic order.
 *
 * Example 1:
 *   Input:  candidates = [2, 3, 6, 7], target = 7
 *   Output: [[2, 2, 3], [7]]
 * Example 2:
 *   Input:  candidates = [2, 3, 5], target = 8
 *   Output: [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
 * Example 3:
 *   Input:  candidates = [7, 3, 2, 2, 6], target = 7   (unsorted, with a duplicate)
 *   Output: [[2, 2, 3], [7]]
 *
 * Constraints:
 *   - target == 0 returns [[]] (the empty combination).
 *   - A null/empty candidates array or a negative target returns an empty list.
 *   - Otherwise, if any candidate is <= 0, throw IllegalArgumentException.
 */
public final class CombinationSum {

    private CombinationSum() {
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
