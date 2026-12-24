package com.kuldeep.dsa.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: Return all unique combinations of candidates that sum to target. Each
 *          candidate may be used unlimited times; order does not matter. (LeetCode 39)
 * Example: candidates [2, 3, 6, 7], target 7 -> [[2, 2, 3], [7]]
 * Pattern: Backtracking with a start index (combinations, not permutations)
 * Approach:
 *  - Sort candidates so we can stop early once a candidate exceeds the remaining sum.
 *  - Recurse with a start index: from position i we may pick candidates[i..end] only,
 *    so [2,3] and [3,2] are never both generated.
 *  - Pass i (not i + 1) when recursing, because the same number can be reused.
 *  - Skip equal neighbours at the same level so duplicate inputs do not repeat results.
 * Time: O(n^(T/m)) roughly, T = target, m = smallest candidate | Space: O(T/m) depth
 */
public final class CombinationSum {

    private CombinationSum() {
    }

    /** Optimal backtracking with start index and early break. */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target < 0) {
            return result;
        }
        int[] sorted = Arrays.copyOf(candidates, candidates.length);
        Arrays.sort(sorted);
        if (sorted[0] <= 0) {
            throw new IllegalArgumentException("Candidates must be positive integers");
        }
        backtrack(sorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int remaining, int start,
                                  List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break; // sorted, so every later candidate is too big as well
            }
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue; // same value already tried at this level
            }
            path.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i, path, result);
            path.remove(path.size() - 1);
        }
    }

    /**
     * Alternative "pick / skip" formulation: at each index either take the candidate
     * (stay on the same index, it can be reused) or skip to the next index.
     * Same results, different tree shape; good for explaining the include/exclude idea.
     */
    public static List<List<Integer>> combinationSumPickOrSkip(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target < 0) {
            return result;
        }
        int[] distinctSorted = Arrays.stream(candidates).distinct().sorted().toArray();
        if (distinctSorted[0] <= 0) {
            throw new IllegalArgumentException("Candidates must be positive integers");
        }
        pickOrSkip(distinctSorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void pickOrSkip(int[] candidates, int remaining, int index,
                                   List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (remaining < 0 || index == candidates.length) {
            return;
        }
        // Pick candidates[index] (and stay, so it can be picked again).
        path.add(candidates[index]);
        pickOrSkip(candidates, remaining - candidates[index], index, path, result);
        path.remove(path.size() - 1);
        // Skip candidates[index] for good.
        pickOrSkip(candidates, remaining, index + 1, path, result);
    }
}
