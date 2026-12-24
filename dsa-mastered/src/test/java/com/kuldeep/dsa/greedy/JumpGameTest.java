package com.kuldeep.dsa.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JumpGameTest {

    @Test
    void reachable() {
        assertTrue(JumpGame.canJump(new int[] {2, 3, 1, 1, 4}));
        assertTrue(JumpGame.canJump(new int[] {2, 0, 0}));
    }

    @Test
    void blockedByZero() {
        assertFalse(JumpGame.canJump(new int[] {3, 2, 1, 0, 4}));
        assertFalse(JumpGame.canJump(new int[] {0, 1}));
    }

    @Test
    void edgeCases() {
        assertTrue(JumpGame.canJump(new int[] {0}));   // already at the last index
        assertFalse(JumpGame.canJump(null));
        assertFalse(JumpGame.canJump(new int[0]));
        assertTrue(JumpGame.canJump(new int[] {Integer.MAX_VALUE, 0, 0})); // no overflow
    }

    @Test
    void dpMatchesGreedy() {
        int[][] cases = {{2, 3, 1, 1, 4}, {3, 2, 1, 0, 4}, {0}, {1, 0, 1}, {1, 1, 0, 1}, {4, 0, 0, 0, 0}};
        for (int[] nums : cases) {
            assertEquals(JumpGame.canJump(nums), JumpGame.canJumpDp(nums));
        }
        assertFalse(JumpGame.canJumpDp(null));
    }
}
