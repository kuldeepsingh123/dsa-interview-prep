package com.kuldeep.dsa.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: Return all permutations of an array of distinct integers (LeetCode 46).
 *          If the input has duplicates, return only unique permutations (LeetCode 47).
 * Example: [1, 2, 3] -> [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 * Pattern: Backtracking (choose / explore / un-choose)
 * Approach:
 *  - Build the permutation one position at a time; used[i] marks numbers already placed.
 *  - At each level try every unused number, recurse, then undo the choice.
 *  - When the path has n numbers, copy it into the result.
 *  - Duplicates: sort first, and skip nums[i] if it equals nums[i-1] and nums[i-1] is
 *    not used in the current path (that branch was already explored).
 * Time: O(n * n!) | Space: O(n) recursion + path (output not counted)
 */
public final class Permutation {

    private Permutation() {
    }

    /** All permutations of distinct integers. */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, boolean[] used, List<Integer> path,
                                  List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;                      // choose
            path.add(nums[i]);
            backtrack(nums, used, path, result); // explore
            path.remove(path.size() - 1);        // un-choose
            used[i] = false;
        }
    }

    /** Unique permutations when the input may contain duplicates. */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        backtrackUnique(sorted, new boolean[sorted.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrackUnique(int[] nums, boolean[] used, List<Integer> path,
                                        List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            // Same value as previous, and previous is free: this branch is a repeat.
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            path.add(nums[i]);
            backtrackUnique(nums, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    /** All unique permutations of the characters of a string, in sorted order. */
    public static List<String> permutations(String text) {
        List<String> result = new ArrayList<>();
        if (text == null) {
            return result;
        }
        char[] chars = text.toCharArray();
        Arrays.sort(chars);
        buildStrings(chars, new boolean[chars.length], new StringBuilder(), result);
        return result;
    }

    private static void buildStrings(char[] chars, boolean[] used, StringBuilder path,
                                     List<String> result) {
        if (path.length() == chars.length) {
            result.add(path.toString());
            return;
        }
        for (int i = 0; i < chars.length; i++) {
            if (used[i] || (i > 0 && chars[i] == chars[i - 1] && !used[i - 1])) {
                continue;
            }
            used[i] = true;
            path.append(chars[i]);
            buildStrings(chars, used, path, result);
            path.deleteCharAt(path.length() - 1);
            used[i] = false;
        }
    }
}
