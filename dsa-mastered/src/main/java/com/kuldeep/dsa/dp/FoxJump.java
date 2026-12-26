package com.kuldeep.dsa.dp;

/**
 * Classic: Fox Jump / Frog Jump over a log (Easy; LeetCode 70 Climbing Stairs, generalised)
 *
 * A fox must cover exactly 'distance' units, and each jump must be one of the sizes in jumps.
 * Return the number of distinct jump sequences (order matters: 1 + 2 and 2 + 1 differ).
 * To cross a log of length L the fox starts on one bank and lands on the other, so it
 * covers L + 1 units: call countWays(L + 1, jumps).
 *
 * Example 1: Input: distance = 4 (log of length 3), jumps = [1,2,3]  Output: 7
 *            Explanation: 1111, 112, 121, 211, 22, 13, 31
 * Example 2: Input: distance = 3, jumps = [1,2,3]  Output: 4
 * Example 3: Input: distance = 1, jumps = [2]  Output: 0
 *
 * Constraints: 0 <= distance <= 90; 1 <= jumps.length <= 10; 1 <= jumps[i] <= 90;
 *              all jumps are distinct. Returns a long (counts grow exponentially).
 *
 * Approach: DP, like climbing stairs. ways[d] = sequences that cover exactly d, ways[0] = 1;
 * the last jump can be any size j <= d, so ways[d] = sum of ways[d - j].
 * Time: O(distance * jumps)  Space: O(distance)
 */
public final class FoxJump {

    private FoxJump() {
    }

    public static long countWays(int distance, int[] jumps) {
        long[] ways = new long[distance + 1];
        ways[0] = 1; // already there: the empty sequence
        for (int d = 1; d <= distance; d++) {
            for (int jump : jumps) {
                if (jump <= d) {
                    ways[d] += ways[d - jump];
                }
            }
        }
        return ways[distance];
    }
}
