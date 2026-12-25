package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("StringToInteger / atoi (LC 8)")
class StringToIntegerTest {

    @Test
    @DisplayName("\"42\" -> 42, \"   -42\" -> -42, \"+7\" -> 7")
    void parsesSimpleNumbers() {
        assertEquals(42, StringToInteger.myAtoi("42"));
        assertEquals(-42, StringToInteger.myAtoi("   -42"));
        assertEquals(7, StringToInteger.myAtoi("+7"));
    }

    @Test
    @DisplayName("stops at the first non-digit: \"4193 with words\" -> 4193, \"0012a42\" -> 12, \"3.14\" -> 3, \"words and 987\" -> 0")
    void stopsAtFirstNonDigit() {
        assertEquals(4193, StringToInteger.myAtoi("4193 with words"));
        assertEquals(0, StringToInteger.myAtoi("words and 987"));
        assertEquals(12, StringToInteger.myAtoi("0012a42"));
        assertEquals(3, StringToInteger.myAtoi("3.14"));
    }

    @Test
    @DisplayName("out of range clamps to MIN_VALUE / MAX_VALUE; exact boundaries parse")
    void clampsOnOverflow() {
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-91283472332"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("91283472332"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("2147483647"));
        assertEquals(Integer.MAX_VALUE, StringToInteger.myAtoi("2147483648"));
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-2147483648"));
        assertEquals(Integer.MIN_VALUE, StringToInteger.myAtoi("-2147483649"));
    }

    @Test
    @DisplayName("null, \"\", \"   \", \"-\", \"+-12\", \" - 5\" -> 0")
    void invalidAndEmptyInput() {
        assertEquals(0, StringToInteger.myAtoi(null));
        assertEquals(0, StringToInteger.myAtoi(""));
        assertEquals(0, StringToInteger.myAtoi("   "));
        assertEquals(0, StringToInteger.myAtoi("-"));
        assertEquals(0, StringToInteger.myAtoi("+-12"));
        assertEquals(0, StringToInteger.myAtoi(" - 5"));
    }
}
