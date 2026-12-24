package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ReverseStringRecursiveTest {

    @Test
    void reversesString() {
        assertEquals("olleh", ReverseStringRecursive.reverse("hello"));
        assertEquals("dcba", ReverseStringRecursive.reverse("abcd"));
        assertEquals("olleh", ReverseStringRecursive.reverseSimple("hello"));
    }

    @Test
    void palindromeAndSpecialCharacters() {
        assertEquals("racecar", ReverseStringRecursive.reverse("racecar"));
        assertEquals("!a b", ReverseStringRecursive.reverse("b a!"));
    }

    @Test
    void edgeCases() {
        assertNull(ReverseStringRecursive.reverse(null));
        assertNull(ReverseStringRecursive.reverseSimple(null));
        assertEquals("", ReverseStringRecursive.reverse(""));
        assertEquals("x", ReverseStringRecursive.reverse("x"));
        assertEquals("", ReverseStringRecursive.reverseSimple(""));
    }
}
