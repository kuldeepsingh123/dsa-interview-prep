package com.kuldeep.dsa.greedy;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("JumpGame (LC 55)")
class JumpGameTest {

    @Test
    @DisplayName("[2,3,1,1,4] -> true; [2,0,0] -> true")
    void reachable() {
        assertTrue(JumpGame.canJump(new int[] {2, 3, 1, 1, 4}));
        assertTrue(JumpGame.canJump(new int[] {2, 0, 0}));
    }

    @Test
    @DisplayName("[3,2,1,0,4] -> false; [0,1] -> false")
    void blockedByZero() {
        assertFalse(JumpGame.canJump(new int[] {3, 2, 1, 0, 4}));
        assertFalse(JumpGame.canJump(new int[] {0, 1}));
    }

    @Test
    @DisplayName("[0] -> true; null / [] -> false; [MAX_VALUE,0,0] -> true without overflow")
    void edgeCases() {
        assertTrue(JumpGame.canJump(new int[] {0}));   // already at the last index
        assertFalse(JumpGame.canJump(null));
        assertFalse(JumpGame.canJump(new int[0]));
        assertTrue(JumpGame.canJump(new int[] {Integer.MAX_VALUE, 0, 0})); // no overflow
    }

}
