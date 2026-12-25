package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ReverseNumber (LC 7)")
class ReverseNumberTest {

    @Test
    @DisplayName("123 -> 321, -123 -> -321, 120 -> 21, 0 -> 0, 5 -> 5")
    void reversesDigits() {
        assertEquals(321, ReverseNumber.reverse(123));
        assertEquals(-321, ReverseNumber.reverse(-123));
        assertEquals(21, ReverseNumber.reverse(120));
        assertEquals(0, ReverseNumber.reverse(0));
        assertEquals(5, ReverseNumber.reverse(5));
    }

    @Test
    @DisplayName("1534236469, MAX_VALUE and MIN_VALUE overflow when reversed -> 0")
    void overflowReturnsZero() {
        assertEquals(0, ReverseNumber.reverse(1534236469));
        assertEquals(0, ReverseNumber.reverse(Integer.MAX_VALUE));
        assertEquals(0, ReverseNumber.reverse(Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("1463847412 -> 2147483641 and -1463847412 -> -2147483641 (just inside the range)")
    void justInsideRange() {
        assertEquals(2147483641, ReverseNumber.reverse(1463847412));
        assertEquals(-2147483641, ReverseNumber.reverse(-1463847412));
    }

}
