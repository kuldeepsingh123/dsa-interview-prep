package com.kuldeep.dsa.bits;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("LonelyInteger (LC 136)")
class LonelyIntegerTest {

    @Test
    @DisplayName("[4,1,2,1,2] -> 4 and [2,2,1] -> 1")
    void findsLonely() {
        assertEquals(4, LonelyInteger.findLonely(new int[] {4, 1, 2, 1, 2}));
        assertEquals(1, LonelyInteger.findLonely(new int[] {2, 2, 1}));
    }

    @Test
    @DisplayName("negative, zero and Integer.MIN_VALUE can be the lonely value")
    void negativesZeroAndExtremes() {
        assertEquals(-3, LonelyInteger.findLonely(new int[] {-3, 7, 7}));
        assertEquals(0, LonelyInteger.findLonely(new int[] {5, 0, 5}));
        assertEquals(Integer.MIN_VALUE,
                LonelyInteger.findLonely(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    @DisplayName("[42] -> 42")
    void singleElement() {
        assertEquals(42, LonelyInteger.findLonely(new int[] {42}));
    }

    @Test
    @DisplayName("null or empty array -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> LonelyInteger.findLonely(null));
        assertThrows(IllegalArgumentException.class, () -> LonelyInteger.findLonely(new int[0]));
    }

}
