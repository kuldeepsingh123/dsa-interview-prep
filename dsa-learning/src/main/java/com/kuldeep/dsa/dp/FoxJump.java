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
 */
public final class FoxJump {

    private FoxJump() {
    }
    public static void main(String[] args){
        int distance =3;
        int[] jumps = {1,2,3};
        System.out.println("Output = "+ countWays(distance, jumps));
    }

    public static long countWays(int distance, int[] jumps) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
