package com.kuldeep.dsa.dp;

import java.util.List;

/**
 * Fox Jump (no LeetCode equivalent; related to LeetCode 70 Climbing Stairs)
 *
 * A fox starts on one bank of a river and must cross a log of length L, landing exactly on the
 * FAR BANK, which is L + 1 units away. Each jump must be one of the allowed sizes. Count and
 * list the distinct jump sequences; order matters (1+2 and 2+1 are different).
 *
 * Methods:
 *   - countWays(distance, jumps), listJumpSequences(distance, jumps): exact distance to cover.
 *   - crossLog(logLength): the log problem with jump sizes {1, 2, 3}, i.e. distance
 *     logLength + 1.
 *
 * Sequences are listed in the order you get by trying jump sizes in the order given.
 *
 * Example 1:
 *   Input:  crossLog(3)   (distance 4, jumps {1, 2, 3})
 *   Output: 7
 * Example 2:
 *   Input:  listJumpSequences(4, [1, 2, 3])
 *   Output: [[1,1,1,1], [1,1,2], [1,2,1], [1,3], [2,1,1], [2,2], [3,1]]
 * Example 3:
 *   Input:  countWays(3, [1, 2, 3])
 *   Output: 4
 *
 * Constraints:
 *   - Return counts as long (they grow very fast). If a count overflows a long, throw
 *     ArithmeticException (do not let it wrap around).
 *   - Distance 0 has exactly one sequence: the empty one.
 *   - Negative distance or log length, null/empty jumps, or any jump <= 0 throw
 *     IllegalArgumentException.
 */
public final class FoxJump {

    private FoxJump() {
    }

    /** Ways to cross a log of this length with jumps of 1, 2 or 3. */
    public static long crossLog(int logLength) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Ways to cover exactly this distance. */
    public static long countWays(int distance, int[] jumps) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Every jump sequence covering exactly this distance. */
    public static List<List<Integer>> listJumpSequences(int distance, int[] jumps) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
