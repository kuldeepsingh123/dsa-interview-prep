package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("FindMedian")
class FindMedianTest {

    @Test
    @DisplayName("odd length -> middle value: [5,1,9,3,7] -> 5.0, [5,1,9,3,7,2,0] -> 3.0")
    void oddLength() {
        assertEquals(5.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7}));
        assertEquals(3.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7, 2, 0}));
    }

    @Test
    @DisplayName("even length -> average of the two middle values: [5,1,9,3,7,2] -> 4.0, [1,2,3,4] -> 2.5")
    void evenLengthAveragesMiddleTwo() {
        assertEquals(4.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7, 2}));
        assertEquals(2.5, FindMedian.findMedian(new int[] {1, 2, 3, 4}));
    }

    @Test
    @DisplayName("single element, all duplicates and negatives: [42] -> 42.0, [7,7,7,7] -> 7.0, [-5,-1,-2,-3] -> -2.5")
    void singleElementDuplicatesAndNegatives() {
        assertEquals(42.0, FindMedian.findMedian(new int[] {42}));
        assertEquals(7.0, FindMedian.findMedian(new int[] {7, 7, 7, 7}));
        assertEquals(-2.5, FindMedian.findMedian(new int[] {-5, -1, -2, -3}));
    }

    @Test
    @DisplayName("[MAX, MAX-1] -> MAX - 0.5 (averaging must not overflow)")
    void noOverflowWhenAveragingLargeValues() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE - 1};
        assertEquals(Integer.MAX_VALUE - 0.5, FindMedian.findMedian(nums));
    }

    @Test
    @DisplayName("input array is left unchanged")
    void doesNotModifyInput() {
        int[] nums = {3, 1, 2};
        FindMedian.findMedian(nums);
        assertArrayEquals(new int[] {3, 1, 2}, nums);
    }

    @Test
    @DisplayName("null or empty array -> IllegalArgumentException")
    void nullOrEmptyThrows() {
        assertThrows(IllegalArgumentException.class, () -> FindMedian.findMedian(null));
        assertThrows(IllegalArgumentException.class, () -> FindMedian.findMedian(new int[0]));
    }

}
