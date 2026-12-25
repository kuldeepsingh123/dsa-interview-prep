package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("TrappingRainWater (LC 42)")
class TrappingRainWaterTest {

    @Test
    @DisplayName("[0,1,0,2,1,0,1,3,2,1,2,1] -> 6; [4,2,0,3,2,5] -> 9")
    void classicExamples() {
        assertEquals(6, TrappingRainWater.trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        assertEquals(9, TrappingRainWater.trap(new int[] {4, 2, 0, 3, 2, 5}));
    }

    @Test
    @DisplayName("rising, falling and flat bars -> 0")
    void noWaterTrapped() {
        assertEquals(0, TrappingRainWater.trap(new int[] {1, 2, 3, 4}));
        assertEquals(0, TrappingRainWater.trap(new int[] {4, 3, 2, 1}));
        assertEquals(0, TrappingRainWater.trap(new int[] {3, 3, 3}));
    }

    @Test
    @DisplayName("null, [], one bar, two bars -> 0")
    void edgeCases() {
        assertEquals(0, TrappingRainWater.trap(null));
        assertEquals(0, TrappingRainWater.trap(new int[0]));
        assertEquals(0, TrappingRainWater.trap(new int[] {5}));
        assertEquals(0, TrappingRainWater.trap(new int[] {5, 1}));
    }

    @Test
    @DisplayName("MAX_VALUE walls: total beyond the int range is returned as long")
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

}
