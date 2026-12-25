package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PalindromeNumber (LC 9)")
class PalindromeNumberTest {

    @Test
    @DisplayName("121, 1221, 0 and 7 are palindromes")
    void palindromes() {
        assertTrue(PalindromeNumber.isPalindrome(121));
        assertTrue(PalindromeNumber.isPalindrome(1221));
        assertTrue(PalindromeNumber.isPalindrome(0));
        assertTrue(PalindromeNumber.isPalindrome(7));
    }

    @Test
    @DisplayName("-121, 10, 123, MAX_VALUE and MIN_VALUE are not")
    void notPalindromes() {
        assertFalse(PalindromeNumber.isPalindrome(-121));
        assertFalse(PalindromeNumber.isPalindrome(10));
        assertFalse(PalindromeNumber.isPalindrome(123));
        assertFalse(PalindromeNumber.isPalindrome(Integer.MAX_VALUE));
        assertFalse(PalindromeNumber.isPalindrome(Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("2147447412 is a palindrome (near MAX_VALUE)")
    void largePalindrome() {
        assertTrue(PalindromeNumber.isPalindrome(2147447412));
    }

}
