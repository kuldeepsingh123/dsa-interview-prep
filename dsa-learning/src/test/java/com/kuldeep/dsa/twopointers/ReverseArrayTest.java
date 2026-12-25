package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ReverseArray")
class ReverseArrayTest {

    @Test
    @DisplayName("odd [1..5] -> [5..1]; even [1,-2,3,-4] -> [-4,3,-2,1]")
    void oddAndEvenLength() {
        int[] odd = {1, 2, 3, 4, 5};
        ReverseArray.reverse(odd);
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, odd);

        int[] even = {1, -2, 3, -4};
        ReverseArray.reverse(even);
        assertArrayEquals(new int[] {-4, 3, -2, 1}, even);
    }

    @Test
    @DisplayName("null is a no-op; [] stays []; [9] stays [9]")
    void edgeCases() {
        assertDoesNotThrow(() -> ReverseArray.reverse(null));
        int[] empty = {};
        ReverseArray.reverse(empty);
        assertArrayEquals(new int[0], empty);
        int[] single = {9};
        ReverseArray.reverse(single);
        assertArrayEquals(new int[] {9}, single);
    }

}
