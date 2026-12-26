package com.kuldeep.dsa.prefixsum;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubarraySumEqualsKTest {

    @Test
    void example1() {
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[] {1, 1, 1}, 2));
    }

    @Test
    void example2() {
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[] {1, 2, 3}, 3));
    }

    @Test
    void negativeNumbers() {
        assertEquals(3, SubarraySumEqualsK.subarraySum(new int[] {1, -1, 0}, 0));
    }

    @Test
    void allZeros() {
        assertEquals(6, SubarraySumEqualsK.subarraySum(new int[] {0, 0, 0}, 0));
    }

    @Test
    void noMatch() {
        assertEquals(0, SubarraySumEqualsK.subarraySum(new int[] {1, 2, 3}, 7));
    }

    @Test
    void singleElement() {
        assertEquals(1, SubarraySumEqualsK.subarraySum(new int[] {5}, 5));
        assertEquals(0, SubarraySumEqualsK.subarraySum(new int[] {5}, 4));
    }

    @Test
    void mixedSigns() {
        assertEquals(4, SubarraySumEqualsK.subarraySum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7));
    }

    @Test
    void negativeK() {
        assertEquals(3, SubarraySumEqualsK.subarraySum(new int[] {-1, -1, 1}, -1));
    }
}
