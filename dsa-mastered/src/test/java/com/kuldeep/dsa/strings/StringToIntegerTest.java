package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StringToIntegerTest {

    @Test
    void parsesSimpleNumbers() {
        assertEquals(42, StringToInteger.myAtoi("42"));
        assertEquals(-42, StringToInteger.myAtoi("   -42"));
        assertEquals(7, StringToInteger.myAtoi("+7"));
    }

    @Test
    void stopsAtFirstNonDigit() {
        assertEquals(4193, StringToInteger.myAtoi("4193 with words"));
        assertEquals(0, StringToInteger.myAtoi("words and 987"));
        assertEquals(12, StringToInteger.myAtoi("0012a42"));
        assertEquals(3, StringToInteger.myAtoi("3.14"));
    }

    @Test
    void clampsOnOverflow() {
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-91283472332"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("91283472332"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("2147483647"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("2147483648"));
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-2147483648"));
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-2147483649"));
    }

    @Test
    void invalidAndEmptyInput() {
        assertEquals(0, StringToInteger.myAtoi(null));
        assertEquals(0, StringToInteger.myAtoi(""));
        assertEquals(0, StringToInteger.myAtoi("   "));
        assertEquals(0, StringToInteger.myAtoi("-"));
        assertEquals(0, StringToInteger.myAtoi("+-12"));
        assertEquals(0, StringToInteger.myAtoi(" - 5"));
    }
}
