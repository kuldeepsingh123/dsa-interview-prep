package com.kuldeep.dsa.backtracking;

import java.util.List;

/**
 * Combination Sum IV (LeetCode 377, Medium)
 *
 * Given positive candidate integers (each usable any number of times) and a target, consider
 * every ORDERED sequence of candidates that sums to target: [1, 2] and [2, 1] are different.
 * Implement both:
 *   - countWays: how many such sequences exist;
 *   - listSequences: the sequences themselves, in lexicographic order.
 *
 * Example 1:
 *   Input:  candidates = [1, 2, 3], target = 4
 *   Output: countWays = 7
 *           listSequences = [[1,1,1,1], [1,1,2], [1,2,1], [1,3], [2,1,1], [2,2], [3,1]]
 * Example 2:
 *   Input:  candidates = [9], target = 3
 *   Output: countWays = 0, listSequences = []
 * Example 3:
 *   Input:  candidates = [1, 2], target = 60
 *   Output: countWays = 2504730781961   (does not fit in an int)
 *
 * Constraints:
 *   - Duplicate candidate values count once: [2, 2], target 4 -> 1 way, [[2, 2]].
 *   - target == 0: countWays returns 1, listSequences returns [[]].
 *   - countWays: negative target returns 0; null/empty candidates return 1 if target == 0, else 0.
 *   - listSequences: null/empty candidates or negative target return an empty list.
 *   - Otherwise, any candidate <= 0 throws IllegalArgumentException.
 *   - If countWays overflows a long, throw ArithmeticException (do not let it wrap around).
 */
public final class CombinationSumOrdered {

    private CombinationSumOrdered() {
    }

    /** Number of ordered sequences that sum to target. */
    public static long countWays(int[] candidates, int target) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** All ordered sequences, in lexicographic order. */
    public static List<List<Integer>> listSequences(int[] candidates, int target) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
