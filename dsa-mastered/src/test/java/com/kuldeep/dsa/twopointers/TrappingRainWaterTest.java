package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TrappingRainWaterTest {

    @Test
    void classicExamples() {
        assertEquals(6, TrappingRainWater.trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        assertEquals(9, TrappingRainWater.trap(new int[] {4, 2, 0, 3, 2, 5}));
    }

    @Test
    void noWaterTrapped() {
        assertEquals(0, TrappingRainWater.trap(new int[] {1, 2, 3, 4}));
        assertEquals(0, TrappingRainWater.trap(new int[] {4, 3, 2, 1}));
        assertEquals(0, TrappingRainWater.trap(new int[] {3, 3, 3}));
    }

    @Test
    void edgeCases() {
        assertEquals(0, TrappingRainWater.trap(null));
        assertEquals(0, TrappingRainWater.trap(new int[0]));
        assertEquals(0, TrappingRainWater.trap(new int[] {5}));
        assertEquals(0, TrappingRainWater.trap(new int[] {5, 1}));
    }

    @Test
    void largeTotalDoesNotOverflow() {
        int[] heights = new int[3];
        heights[0] = Integer.MAX_VALUE;
        heights[2] = Integer.MAX_VALUE;
        // Wider basin: 1000 empty cells between two max-height walls.
        int[] wide = new int[1002];
        wide[0] = Integer.MAX_VALUE;
        wide[1001] = Integer.MAX_VALUE;
        assertEquals(Integer.MAX_VALUE, TrappingRainWater.trap(heights));
        assertEquals(1000L * Integer.MAX_VALUE, TrappingRainWater.trap(wide));
    }

    @Test
    void bruteForceMatches() {
        int[] heights = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        assertEquals(TrappingRainWater.trap(heights), TrappingRainWater.trapBruteForce(heights));
        assertEquals(0, TrappingRainWater.trapBruteForce(null));
    }
}
