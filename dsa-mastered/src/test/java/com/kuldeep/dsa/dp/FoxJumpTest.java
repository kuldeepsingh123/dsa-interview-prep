package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FoxJumpTest {

    @Test
    void example1LogOfLengthThree() {
        assertEquals(7, FoxJump.countWays(3 + 1, new int[] {1, 2, 3}));
    }

    @Test
    void example2() {
        assertEquals(4, FoxJump.countWays(3, new int[] {1, 2, 3}));
    }

    @Test
    void example3Impossible() {
        assertEquals(0, FoxJump.countWays(1, new int[] {2}));
    }

    @Test
    void zeroDistance() {
        assertEquals(1, FoxJump.countWays(0, new int[] {1, 2, 3}));
    }

    @Test
    void singleJumpSize() {
        assertEquals(1, FoxJump.countWays(6, new int[] {2}));
        assertEquals(0, FoxJump.countWays(7, new int[] {2}));
    }

    @Test
    void customJumps() {
        assertEquals(6, FoxJump.countWays(5, new int[] {1, 3, 4}));
    }

    @Test
    void largeCountNeedsLong() {
        assertEquals(37889062373143906L, FoxJump.countWays(80, new int[] {1, 2}));
    }
}
