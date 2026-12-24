package com.kuldeep.dsa.bits;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LonelyIntegerTest {

    @Test
    void findsLonely() {
        assertEquals(4, LonelyInteger.findLonely(new int[] {4, 1, 2, 1, 2}));
        assertEquals(1, LonelyInteger.findLonely(new int[] {2, 2, 1}));
    }

    @Test
    void negativesZeroAndExtremes() {
        assertEquals(-3, LonelyInteger.findLonely(new int[] {-3, 7, 7}));
        assertEquals(0, LonelyInteger.findLonely(new int[] {5, 0, 5}));
        assertEquals(Integer.MIN_VALUE,
                LonelyInteger.findLonely(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void singleElement() {
        assertEquals(42, LonelyInteger.findLonely(new int[] {42}));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> LonelyInteger.findLonely(null));
        assertThrows(IllegalArgumentException.class, () -> LonelyInteger.findLonely(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> LonelyInteger.findLonelyWithMap(new int[] {1, 1}));
    }

    @Test
    void mapVersionMatches() {
        int[] nums = {9, -1, 3, 9, 3};
        assertEquals(LonelyInteger.findLonely(nums), LonelyInteger.findLonelyWithMap(nums));
    }
}
