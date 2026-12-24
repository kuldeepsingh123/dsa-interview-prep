package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReverseNumberTest {

    @Test
    void reversesDigits() {
        assertEquals(321, ReverseNumber.reverse(123));
        assertEquals(-321, ReverseNumber.reverse(-123));
        assertEquals(21, ReverseNumber.reverse(120));
        assertEquals(0, ReverseNumber.reverse(0));
        assertEquals(5, ReverseNumber.reverse(5));
    }

    @Test
    void overflowReturnsZero() {
        assertEquals(0, ReverseNumber.reverse(1534236469));
        assertEquals(0, ReverseNumber.reverse(Integer.MAX_VALUE));
        assertEquals(0, ReverseNumber.reverse(Integer.MIN_VALUE));
    }

    @Test
    void justInsideRange() {
        assertEquals(2147483641, ReverseNumber.reverse(1463847412));
        assertEquals(-2147483641, ReverseNumber.reverse(-1463847412));
    }

    @Test
    void longVersionMatches() {
        int[] cases = {123, -123, 120, 0, 1534236469, Integer.MAX_VALUE, Integer.MIN_VALUE, 1463847412, -1463847412};
        for (int n : cases) {
            assertEquals(ReverseNumber.reverse(n), ReverseNumber.reverseUsingLong(n));
        }
    }
}
