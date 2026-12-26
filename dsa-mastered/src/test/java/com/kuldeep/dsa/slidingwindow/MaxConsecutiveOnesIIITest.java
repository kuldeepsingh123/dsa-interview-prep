package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MaxConsecutiveOnesIIITest {

    @Test
    void example1() {
        assertEquals(6, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2));
    }

    @Test
    void example2() {
        assertEquals(10, MaxConsecutiveOnesIII.longestOnes(
                new int[] {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3));
    }

    @Test
    void kZero() {
        assertEquals(3, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 0, 1, 1, 1}, 0));
    }

    @Test
    void allZerosNoFlips() {
        assertEquals(0, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 0, 0}, 0));
    }

    @Test
    void allZerosSomeFlips() {
        assertEquals(2, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 0, 0, 0}, 2));
    }

    @Test
    void enoughFlipsForEverything() {
        assertEquals(5, MaxConsecutiveOnesIII.longestOnes(new int[] {0, 1, 0, 1, 0}, 3));
    }

    @Test
    void allOnes() {
        assertEquals(4, MaxConsecutiveOnesIII.longestOnes(new int[] {1, 1, 1, 1}, 0));
    }
}
