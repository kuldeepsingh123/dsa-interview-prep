package com.kuldeep.dsa.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: LeetCode 377 "Combination Sum IV". Given positive candidates (each reusable)
 *          and a target, count (and optionally list) every ORDERED sequence that sums to
 *          target. Despite the LeetCode name, order matters: [1,2] and [2,1] both count.
 * Example: candidates [1, 2, 3], target 4 -> 7
 *          [[1,1,1,1],[1,1,2],[1,2,1],[1,3],[2,1,1],[2,2],[3,1]]
 * Pattern: Dynamic programming (count) / Backtracking without a start index (list)
 * Approach:
 *  - countWays: ways[t] = number of ordered sequences summing to t; ways[0] = 1.
 *    Any candidate c can be the LAST number, so ways[t] = sum of ways[t - c].
 *    Outer loop over targets, inner over candidates (swap them and you get LC 518 instead).
 *  - listSequences: the CombinationSum template, but each level loops over ALL candidates
 *    (no start index), which is exactly what makes order matter.
 *  - Duplicate candidate values are removed first so they do not double-count.
 *  - Same recurrence as CoinChangePermutations and FoxJump (ordered ways to reach a total).
 *  - Counts grow exponentially, so long is used; Math.addExact makes an overflowing count
 *    throw ArithmeticException instead of silently wrapping.
 * Time: countWays O(T * n); listSequences O(n^(T/m)), m = smallest candidate
 * Space: countWays O(T); listSequences O(T/m) recursion depth (output not counted)
 */
public final class CombinationSumOrdered {

    private CombinationSumOrdered() {
    }

    /** Optimal: bottom-up DP, returns the number of ordered sequences. */
    public static long countWays(int[] candidates, int target) {
        if (target < 0) {
            return 0;
        }
        long[] ways = new long[target + 1];
        ways[0] = 1;
        if (candidates == null || candidates.length == 0) {
            return ways[target];
        }
        int[] distinct = distinctSortedPositive(candidates);
        for (int t = 1; t <= target; t++) {
            for (int candidate : distinct) {
                if (candidate > t) {
                    break;
                }
                ways[t] = Math.addExact(ways[t], ways[t - candidate]);
            }
        }
        return ways[target];
    }

    /** Backtracking: lists every ordered sequence (use for small targets). */
    public static List<List<Integer>> listSequences(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target < 0) {
            return result;
        }
        backtrack(distinctSortedPositive(candidates), target, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int remaining, List<Integer> path,
                                  List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int candidate : candidates) {
            if (candidate > remaining) {
                break; // sorted, so later candidates are too big as well
            }
            path.add(candidate);
            backtrack(candidates, remaining - candidate, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static int[] distinctSortedPositive(int[] candidates) {
        int[] distinct = Arrays.stream(candidates).distinct().sorted().toArray();
        if (distinct[0] <= 0) {
            throw new IllegalArgumentException("Candidates must be positive integers");
        }
        return distinct;
    }
}
