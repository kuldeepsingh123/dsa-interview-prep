package com.kuldeep.dsa.prefixsum;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("560. Subarray Sum Equals K (Medium)")
class SubarraySumEqualsKTest {

    @Test
    @DisplayName("nums [1,1,1], k 2 -> 2")
    void example1() {
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[] {1, 1, 1}, 2));
    }

    @Test
    @DisplayName("nums [1,2,3], k 3 -> 2 ([1,2] and [3])")
    void example2() {
        assertEquals(2, SubarraySumEqualsK.subarraySum(new int[] {1, 2, 3}, 3));
    }

    @Test
    @DisplayName("nums [1,-1,0], k 0 -> 3 ([1,-1], [0], [1,-1,0])")
    void negativeNumbers() {
        assertEquals(3, SubarraySumEqualsK.subarraySum(new int[] {1, -1, 0}, 0));
    }

    @Test
    @DisplayName("nums [0,0,0], k 0 -> 6 (every subarray)")
    void allZeros() {
        assertEquals(6, SubarraySumEqualsK.subarraySum(new int[] {0, 0, 0}, 0));
    }

    @Test
    @DisplayName("nums [1,2,3], k 7 -> 0")
    void noMatch() {
        assertEquals(0, SubarraySumEqualsK.subarraySum(new int[] {1, 2, 3}, 7));
    }

    @Test
    @DisplayName("single element: [5], k 5 -> 1; k 4 -> 0")
    void singleElement() {
        assertEquals(1, SubarraySumEqualsK.subarraySum(new int[] {5}, 5));
        assertEquals(0, SubarraySumEqualsK.subarraySum(new int[] {5}, 4));
    }

    @Test
    @DisplayName("nums [3,4,7,2,-3,1,4,2], k 7 -> 4")
    void mixedSigns() {
        assertEquals(4, SubarraySumEqualsK.subarraySum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7));
    }

    @Test
    @DisplayName("nums [-1,-1,1], k -1 -> 3")
    void negativeK() {
        assertEquals(3, SubarraySumEqualsK.subarraySum(new int[] {-1, -1, 1}, -1));
    }
}
