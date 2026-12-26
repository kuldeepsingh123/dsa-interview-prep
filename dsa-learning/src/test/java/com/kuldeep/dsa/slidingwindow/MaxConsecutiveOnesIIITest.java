package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("1004. Max Consecutive Ones III (Medium)")
class MaxConsecutiveOnesIIITest {

    @Test
    @DisplayName("nums [1,1,1,0,0,0,1,1,1,1,0], k 2 -> 6")
    void example1() {
        assertEquals(6, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2));
    }

    @Test
    @DisplayName("nums [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k 3 -> 10")
    void example2() {
        assertEquals(10, MaxConsecutiveOnesIII.longestOnes(
                new int[] {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3));
    }

    @Test
    @DisplayName("k 0 -> longest run of 1's")
    void kZero() {
        assertEquals(3, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 0, 1, 1, 1}, 0));
    }

    @Test
    @DisplayName("all zeros, k 0 -> 0")
    void allZerosNoFlips() {
        assertEquals(0, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 0, 0}, 0));
    }

    @Test
    @DisplayName("all zeros, k 2 -> 2")
    void allZerosSomeFlips() {
        assertEquals(2, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 0, 0, 0}, 2));
    }

    @Test
    @DisplayName("k >= number of zeros -> whole array")
    void enoughFlipsForEverything() {
        assertEquals(5, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 1, 0, 1, 0}, 3));
    }

    @Test
    @DisplayName("all ones -> whole array")
    void allOnes() {
        assertEquals(4, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 1, 1}, 0));
    }
}
