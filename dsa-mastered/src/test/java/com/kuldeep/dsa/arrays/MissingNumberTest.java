package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MissingNumberTest {

    @Test
    void findsMissingInMiddle() {
        assertEquals(2, MissingNumber.missingNumber(new int[] {3, 0, 1}));
        assertEquals(8, MissingNumber.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1}));
    }

    @Test
    void missingAtEitherEnd() {
        assertEquals(2, MissingNumber.missingNumber(new int[] {0, 1}));
        assertEquals(0, MissingNumber.missingNumber(new int[] {1, 2}));
    }

    @Test
    void singleAndEmpty() {
        assertEquals(1, MissingNumber.missingNumber(new int[] {0}));
        assertEquals(0, MissingNumber.missingNumber(new int[] {1}));
        assertEquals(0, MissingNumber.missingNumber(new int[0]));
    }

    @Test
    void sumVersionMatchesAndHandlesLargeInput() {
        int n = 100_000;
        int[] nums = new int[n];
        int missing = 54_321;
        int write = 0;
        for (int value = 0; value <= n; value++) {
            if (value != missing) {
                nums[write++] = value;
            }
        }
        assertEquals(missing, MissingNumber.missingNumber(nums));
        assertEquals(missing, MissingNumber.missingNumberBySum(nums));
    }

    @Test
    void nullThrows() {
        assertThrows(IllegalArgumentException.class, () -> MissingNumber.missingNumber(null));
        assertThrows(IllegalArgumentException.class, () -> MissingNumber.missingNumberBySum(null));
    }
}
