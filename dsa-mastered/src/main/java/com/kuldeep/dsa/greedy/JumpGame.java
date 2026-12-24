package com.kuldeep.dsa.greedy;

/**
 * Problem: nums[i] is the maximum jump length from index i. Starting at index 0,
 *          return true if you can reach the last index. (LeetCode 55)
 * Example: [2, 3, 1, 1, 4] -> true ; [3, 2, 1, 0, 4] -> false
 * Pattern: Greedy (track the furthest reachable index)
 * Approach:
 *  - Keep 'furthest' = the furthest index reachable so far.
 *  - Walk left to right; if i is beyond furthest, index i is unreachable: return false.
 *  - Otherwise update furthest = max(furthest, i + nums[i]).
 *  - As soon as furthest reaches the last index, return true.
 * Time: O(n) | Space: O(1)
 */
public final class JumpGame {

    private JumpGame() {
    }

    /** Optimal: greedy furthest-reach scan. */
    public static boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int lastIndex = nums.length - 1;
        long furthest = 0; // long: i + nums[i] can overflow int
        for (int i = 0; i <= lastIndex; i++) {
            if (i > furthest) {
                return false;
            }
            furthest = Math.max(furthest, (long) i + nums[i]);
            if (furthest >= lastIndex) {
                return true;
            }
        }
        return true;
    }

    /** Brute force DP: reachable[i] is true if some reachable j can jump to i. O(n^2). */
    public static boolean canJumpDp(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        boolean[] reachable = new boolean[nums.length];
        reachable[0] = true;
        for (int i = 0; i < nums.length; i++) {
            if (!reachable[i]) {
                continue;
            }
            long maxTarget = Math.min((long) nums.length - 1, (long) i + nums[i]);
            for (int target = i + 1; target <= maxTarget; target++) {
                reachable[target] = true;
            }
        }
        return reachable[nums.length - 1];
    }
}
