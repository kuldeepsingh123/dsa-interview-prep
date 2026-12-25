package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MissingNumber (LC 268)")
class MissingNumberTest {

    @Test
    @DisplayName("[3,0,1] -> 2 and [9,6,4,2,3,5,7,0,1] -> 8")
    void findsMissingInMiddle() {
        assertEquals(2, MissingNumber.missingNumber(new int[] {3, 0, 1}));
        assertEquals(8, MissingNumber.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1}));
    }

    @Test
    @DisplayName("missing at the end [0,1] -> 2, at the start [1,2] -> 0")
    void missingAtEitherEnd() {
        assertEquals(2, MissingNumber.missingNumber(new int[] {0, 1}));
        assertEquals(0, MissingNumber.missingNumber(new int[] {1, 2}));
    }

    @Test
    @DisplayName("[0] -> 1, [1] -> 0, [] -> 0")
    void singleAndEmpty() {
        assertEquals(1, MissingNumber.missingNumber(new int[] {0}));
        assertEquals(0, MissingNumber.missingNumber(new int[] {1}));
        assertEquals(0, MissingNumber.missingNumber(new int[0]));
    }

    @Test
    @DisplayName("0..100000 without 54321 -> 54321")
    void handlesLargeInput() {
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
    }

    @Test
    @DisplayName("null array -> IllegalArgumentException")
    void nullThrows() {
        assertThrows(IllegalArgumentException.class, () -> MissingNumber.missingNumber(null));
    }
}
