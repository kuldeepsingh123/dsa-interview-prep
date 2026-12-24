package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PalindromeStringTest {

    @Test
    void phrasePalindromes() {
        assertTrue(PalindromeString.isPalindrome("A man, a plan, a canal: Panama"));
        assertTrue(PalindromeString.isPalindrome("Madam"));
        assertFalse(PalindromeString.isPalindrome("race a car"));
        assertFalse(PalindromeString.isPalindrome("0P")); // digits count
    }

    @Test
    void exactPalindromes() {
        assertTrue(PalindromeString.isExactPalindrome("racecar"));
        assertTrue(PalindromeString.isExactPalindrome("abba"));
        assertFalse(PalindromeString.isExactPalindrome("Madam"));
    }

    @Test
    void edgeCases() {
        assertFalse(PalindromeString.isPalindrome(null));
        assertTrue(PalindromeString.isPalindrome(""));
        assertTrue(PalindromeString.isPalindrome(" "));
        assertTrue(PalindromeString.isPalindrome(".,!"));
        assertTrue(PalindromeString.isPalindrome("x"));
        assertFalse(PalindromeString.isExactPalindrome(null));
    }

    @Test
    void reversingVersionMatches() {
        for (String text : new String[] {"A man, a plan, a canal: Panama", "race a car", "", "ab", "0P"}) {
            assertEquals(PalindromeString.isPalindrome(text), PalindromeString.isPalindromeByReversing(text));
        }
        assertFalse(PalindromeString.isPalindromeByReversing(null));
    }
}
