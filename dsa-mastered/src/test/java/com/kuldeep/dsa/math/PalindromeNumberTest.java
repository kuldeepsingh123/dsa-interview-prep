package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PalindromeNumberTest {

    @Test
    void palindromes() {
        assertTrue(PalindromeNumber.isPalindrome(121));
        assertTrue(PalindromeNumber.isPalindrome(1221));
        assertTrue(PalindromeNumber.isPalindrome(0));
        assertTrue(PalindromeNumber.isPalindrome(7));
    }

    @Test
    void notPalindromes() {
        assertFalse(PalindromeNumber.isPalindrome(-121));
        assertFalse(PalindromeNumber.isPalindrome(10));
        assertFalse(PalindromeNumber.isPalindrome(123));
        assertFalse(PalindromeNumber.isPalindrome(Integer.MAX_VALUE));
        assertFalse(PalindromeNumber.isPalindrome(Integer.MIN_VALUE));
    }

    @Test
    void largePalindrome() {
        assertTrue(PalindromeNumber.isPalindrome(2147447412));
    }

    @Test
    void fullReverseMatches() {
        int[] cases = {121, 1221, 0, 7, -121, 10, 123, Integer.MAX_VALUE, 2147447412, 1000000001};
        for (int n : cases) {
            assertEquals(PalindromeNumber.isPalindrome(n), PalindromeNumber.isPalindromeFullReverse(n));
        }
    }
}
