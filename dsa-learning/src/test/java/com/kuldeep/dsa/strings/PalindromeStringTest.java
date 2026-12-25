package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PalindromeString (LC 125)")
class PalindromeStringTest {

    @Test
    @DisplayName("\"A man, a plan, a canal: Panama\" and \"Madam\" -> true; \"race a car\", \"0P\" -> false")
    void phrasePalindromes() {
        assertTrue(PalindromeString.isPalindrome("A man, a plan, a canal: Panama"));
        assertTrue(PalindromeString.isPalindrome("Madam"));
        assertFalse(PalindromeString.isPalindrome("race a car"));
        assertFalse(PalindromeString.isPalindrome("0P")); // digits count
    }

    @Test
    @DisplayName("isExactPalindrome: \"racecar\", \"abba\" -> true; \"Madam\" -> false (case-sensitive)")
    void exactPalindromes() {
        assertTrue(PalindromeString.isExactPalindrome("racecar"));
        assertTrue(PalindromeString.isExactPalindrome("abba"));
        assertFalse(PalindromeString.isExactPalindrome("Madam"));
    }

    @Test
    @DisplayName("null -> false; \"\", \" \", \".,!\", \"x\" -> true")
    void edgeCases() {
        assertFalse(PalindromeString.isPalindrome(null));
        assertTrue(PalindromeString.isPalindrome(""));
        assertTrue(PalindromeString.isPalindrome(" "));
        assertTrue(PalindromeString.isPalindrome(".,!"));
        assertTrue(PalindromeString.isPalindrome("x"));
        assertFalse(PalindromeString.isExactPalindrome(null));
    }

}
