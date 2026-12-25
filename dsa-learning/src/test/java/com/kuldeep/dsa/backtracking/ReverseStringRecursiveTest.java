package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ReverseStringRecursive")
class ReverseStringRecursiveTest {

    @Test
    @DisplayName("\"hello\" -> \"olleh\", \"abcd\" -> \"dcba\"")
    void reversesString() {
        assertEquals("olleh", ReverseStringRecursive.reverse("hello"));
        assertEquals("dcba", ReverseStringRecursive.reverse("abcd"));
    }

    @Test
    @DisplayName("palindrome unchanged; spaces and symbols reversed: \"b a!\" -> \"!a b\"")
    void palindromeAndSpecialCharacters() {
        assertEquals("racecar", ReverseStringRecursive.reverse("racecar"));
        assertEquals("!a b", ReverseStringRecursive.reverse("b a!"));
    }

    @Test
    @DisplayName("null -> null, \"\" -> \"\", \"x\" -> \"x\"")
    void edgeCases() {
        assertNull(ReverseStringRecursive.reverse(null));
        assertEquals("", ReverseStringRecursive.reverse(""));
        assertEquals("x", ReverseStringRecursive.reverse("x"));
    }
}
