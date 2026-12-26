package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classic: Fox Jump / Frog Jump over a log (Easy; LeetCode 70 Climbing Stairs, generalised)")
class FoxJumpTest {

    @Test
    @DisplayName("distance 4 (log of length 3), jumps [1,2,3] -> 7")
    void example1LogOfLengthThree() {
        assertEquals(7, FoxJump.countWays(3 + 1, new int[] {1, 2, 3}));
    }

    @Test
    @DisplayName("distance 3, jumps [1,2,3] -> 4")
    void example2() {
        assertEquals(4, FoxJump.countWays(3, new int[] {1, 2, 3}));
    }

    @Test
    @DisplayName("distance 1, jumps [2] -> 0 (impossible)")
    void example3Impossible() {
        assertEquals(0, FoxJump.countWays(1, new int[] {2}));
    }

    @Test
    @DisplayName("distance 0 -> 1 (the empty sequence)")
    void zeroDistance() {
        assertEquals(1, FoxJump.countWays(0, new int[] {1, 2, 3}));
    }

    @Test
    @DisplayName("single jump size [2]: distance 6 -> 1, distance 7 -> 0")
    void singleJumpSize() {
        assertEquals(1, FoxJump.countWays(6, new int[] {2}));
        assertEquals(0, FoxJump.countWays(7, new int[] {2}));
    }

    @Test
    @DisplayName("jumps [1,3,4], distance 5 -> 6 (11111, 113, 131, 311, 14, 41)")
    void customJumps() {
        assertEquals(6, FoxJump.countWays(5, new int[] {1, 3, 4}));
    }

    @Test
    @DisplayName("distance 80, jumps [1,2] -> 37889062373143906 (needs long)")
    void largeCountNeedsLong() {
        assertEquals(37889062373143906L, FoxJump.countWays(80, new int[] {1, 2}));
    }
}
