package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FindMedianTest {

    @Test
    void oddLength() {
        assertEquals(5.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7}));
        assertEquals(3.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7, 2, 0}));
    }

    @Test
    void evenLengthAveragesMiddleTwo() {
        assertEquals(4.0, FindMedian.findMedian(new int[] {5, 1, 9, 3, 7, 2}));
        assertEquals(2.5, FindMedian.findMedian(new int[] {1, 2, 3, 4}));
    }

    @Test
    void singleElementDuplicatesAndNegatives() {
        assertEquals(42.0, FindMedian.findMedian(new int[] {42}));
        assertEquals(7.0, FindMedian.findMedian(new int[] {7, 7, 7, 7}));
        assertEquals(-2.5, FindMedian.findMedian(new int[] {-5, -1, -2, -3}));
    }

    @Test
    void noOverflowWhenAveragingLargeValues() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE - 1};
        assertEquals(Integer.MAX_VALUE - 0.5, FindMedian.findMedian(nums));
        assertEquals(Integer.MAX_VALUE - 0.5, FindMedian.findMedianBySorting(nums));
    }

    @Test
    void doesNotModifyInput() {
        int[] nums = {3, 1, 2};
        FindMedian.findMedian(nums);
        assertArrayEquals(new int[] {3, 1, 2}, nums);
    }

    @Test
    void nullOrEmptyThrows() {
        assertThrows(IllegalArgumentException.class, () -> FindMedian.findMedian(null));
        assertThrows(IllegalArgumentException.class, () -> FindMedian.findMedian(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> FindMedian.findMedianBySorting(new int[0]));
    }

    @Test
    void quickselectMatchesSortingOnRandomArrays() {
        Random random = new Random(7);
        for (int trial = 0; trial < 200; trial++) {
            int[] nums = new int[1 + random.nextInt(30)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(21) - 10;
            }
            assertEquals(FindMedian.findMedianBySorting(nums), FindMedian.findMedian(nums));
        }
    }
}
