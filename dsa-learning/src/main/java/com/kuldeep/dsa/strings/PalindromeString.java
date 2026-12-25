package com.kuldeep.dsa.strings;

/**
 * Valid Palindrome (LeetCode 125, Easy), plus a strict variant
 *
 * Implement:
 *   - isPalindrome: true if, after lowercasing and removing every non-alphanumeric character,
 *     the text reads the same forward and backward;
 *   - isExactPalindrome: true if the text is exactly the same reversed (case-sensitive,
 *     every character counts).
 *
 * Example 1:
 *   Input:  isPalindrome("A man, a plan, a canal: Panama")
 *   Output: true
 * Example 2:
 *   Input:  isPalindrome("race a car")
 *   Output: false
 * Example 3:
 *   Input:  isExactPalindrome("Madam")
 *   Output: false   (isPalindrome("Madam") is true)
 *
 * Constraints:
 *   - Digits count as alphanumeric: isPalindrome("0P") is false.
 *   - "" and strings with no alphanumerics (" ", ".,!") are palindromes.
 *   - null returns false for both methods.
 */
public final class PalindromeString {

    private PalindromeString() {
    }

    /** Palindrome ignoring case and non-alphanumerics. */
    public static boolean isPalindrome(String text) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** Exact, case-sensitive palindrome. */
    public static boolean isExactPalindrome(String text) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
