package com.kuldeep.dsa.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: A fox starts on one bank of a river and must cross a log of length L to land on
 *          the far bank. It may jump any allowed size (default 1, 2 or 3). Count (or list)
 *          the distinct jump sequences; order matters.
 *          IMPORTANT: the fox starts ON the near bank and must land ON the far bank, so it
 *          covers L + 1 units, not L. crossLog(L) handles that by calling the core methods
 *          with distance = L + 1. The core methods take the exact distance to cover.
 * Example: jumps [1, 2, 3], log length 3 -> distance 4 -> 7 sequences
 *          (1111, 112, 121, 211, 22, 13, 31)
 * Pattern: Dynamic programming (climbing stairs, generalised)
 * Approach:
 *  - ways[d] = number of jump sequences that cover exactly distance d; ways[0] = 1.
 *  - The last jump could be any allowed size j, so ways[d] = sum of ways[d - j].
 *  - Uses long because the count grows exponentially.
 *  - Backtracking (listJumpSequences) returns the actual sequences: useful for small inputs.
 * Time: O(D * k), D = distance, k = number of jump sizes | Space: O(D)
 */
public final class FoxJump {

    /** Jump sizes used by crossLog(logLength) when none are given. */
    private static final int[] DEFAULT_JUMPS = {1, 2, 3};

    private FoxJump() {
    }

    /** Crosses a log of the given length with jumps of 1, 2 or 3: covers logLength + 1. */
    public static long crossLog(int logLength) {
        return crossLog(logLength, DEFAULT_JUMPS);
    }

    /** Crosses a log of the given length with custom jumps: covers logLength + 1. */
    public static long crossLog(int logLength, int[] jumps) {
        validateLogLength(logLength);
        return countWays(logLength + 1, jumps);
    }

    /** Every jump sequence that crosses the log (covers logLength + 1). */
    public static List<List<Integer>> crossLogSequences(int logLength, int[] jumps) {
        validateLogLength(logLength);
        return listJumpSequences(logLength + 1, jumps);
    }

    /** Core DP: number of ordered jump sequences covering exactly 'distance'. */
    public static long countWays(int distance, int[] jumps) {
        validate(distance, jumps);
        long[] ways = new long[distance + 1];
        ways[0] = 1;
        for (int d = 1; d <= distance; d++) {
            for (int jump : jumps) {
                if (jump <= d) {
                    ways[d] += ways[d - jump];
                }
            }
        }
        return ways[distance];
    }

    /** Core backtracking: every ordered jump sequence covering exactly 'distance'. */
    public static List<List<Integer>> listJumpSequences(int distance, int[] jumps) {
        validate(distance, jumps);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(jumps, distance, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] jumps, int remaining, List<Integer> path,
                                  List<List<Integer>> result) {
        if (remaining == 0) {             // landed exactly on the target
            result.add(new ArrayList<>(path));
            return;
        }
        if (remaining < 0) {              // overshot
            return;
        }
        for (int jump : jumps) {          // try every jump
            path.add(jump);
            backtrack(jumps, remaining - jump, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static void validateLogLength(int logLength) {
        if (logLength < 0) {
            throw new IllegalArgumentException("log length must not be negative");
        }
    }

    private static void validate(int distance, int[] jumps) {
        if (distance < 0) {
            throw new IllegalArgumentException("distance must not be negative");
        }
        if (jumps == null || jumps.length == 0) {
            throw new IllegalArgumentException("at least one jump size is required");
        }
        for (int jump : jumps) {
            if (jump <= 0) {
                throw new IllegalArgumentException("jump sizes must be positive");
            }
        }
    }
}
