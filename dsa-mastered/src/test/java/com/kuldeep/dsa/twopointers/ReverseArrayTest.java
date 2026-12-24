package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class ReverseArrayTest {

    @Test
    void oddAndEvenLength() {
        int[] odd = {1, 2, 3, 4, 5};
        ReverseArray.reverse(odd);
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, odd);

        int[] even = {1, -2, 3, -4};
        ReverseArray.reverse(even);
        assertArrayEquals(new int[] {-4, 3, -2, 1}, even);
    }

    @Test
    void edgeCases() {
        assertDoesNotThrow(() -> ReverseArray.reverse(null));
        int[] empty = {};
        ReverseArray.reverse(empty);
        assertArrayEquals(new int[0], empty);
        int[] single = {9};
        ReverseArray.reverse(single);
        assertArrayEquals(new int[] {9}, single);
    }

    @Test
    void reversedCopyLeavesInputAlone() {
        int[] nums = {1, 2, 3};
        assertArrayEquals(new int[] {3, 2, 1}, ReverseArray.reversedCopy(nums));
        assertArrayEquals(new int[] {1, 2, 3}, nums);
        assertArrayEquals(new int[0], ReverseArray.reversedCopy(null));
    }
}
