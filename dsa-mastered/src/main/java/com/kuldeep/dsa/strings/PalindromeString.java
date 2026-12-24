package com.kuldeep.dsa.strings;

/**
 * Problem: A phrase is a palindrome if, after lowercasing and removing all
 *          non-alphanumeric characters, it reads the same forwards and backwards. (LeetCode 125)
 * Example: "A man, a plan, a canal: Panama" -> true ; "race a car" -> false
 * Pattern: Two pointers (converging)
 * Approach:
 *  - Put one pointer at each end of the string.
 *  - Skip characters that are not letters or digits.
 *  - Compare the two characters ignoring case; any mismatch means false.
 *  - Move both pointers inward until they meet. No extra string is built.
 * Time: O(n) | Space: O(1)
 */
public final class PalindromeString {

    private PalindromeString() {
    }

    /** Optimal: two pointers, ignoring case and non-alphanumeric characters. */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            char leftChar = text.charAt(left);
            char rightChar = text.charAt(right);
            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
            } else if (!Character.isLetterOrDigit(rightChar)) {
                right--;
            } else {
                if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }

    /** Strict version: exact characters, case-sensitive ("Madam" is not a palindrome). */
    public static boolean isExactPalindrome(String text) {
        if (text == null) {
            return false;
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /** Brute force: clean the string, reverse it, compare. O(n) time but O(n) extra space. */
    public static boolean isPalindromeByReversing(String text) {
        if (text == null) {
            return false;
        }
        StringBuilder cleaned = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch));
            }
        }
        String forward = cleaned.toString();
        String backward = cleaned.reverse().toString();
        return forward.equals(backward);
    }
}
