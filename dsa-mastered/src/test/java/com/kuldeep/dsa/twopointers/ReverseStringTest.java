package com.kuldeep.dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ReverseStringTest {

    @Test
    void reversesCharArrayInPlace() {
        char[] chars = {'h', 'e', 'l', 'l', 'o'};
        ReverseString.reverse(chars);
        assertArrayEquals(new char[] {'o', 'l', 'l', 'e', 'h'}, chars);
    }

    @Test
    void reversesString() {
        assertEquals("olleh", ReverseString.reverse("hello"));
        assertEquals("dcba", ReverseString.reverse("abcd"));
        assertEquals("!dlrow ,olleH", ReverseString.reverse("Hello, world!"));
    }

    @Test
    void edgeCases() {
        assertNull(ReverseString.reverse((String) null));
        assertDoesNotThrow(() -> ReverseString.reverse((char[]) null));
        assertEquals("", ReverseString.reverse(""));
        assertEquals("a", ReverseString.reverse("a"));
    }
}
