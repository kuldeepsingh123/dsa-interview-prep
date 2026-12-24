package com.kuldeep.dsa.backtracking;

/**
 * Problem: Reverse a string using recursion (no loops).
 * Example: "hello" -> "olleh"
 * Pattern: Recursion (divide into first char + rest / two-pointer recursion)
 * Approach:
 *  - Base case: empty or single-character string is its own reverse.
 *  - Recursive idea: reverse(s) = reverse(s.substring(1)) + s.charAt(0).
 *  - That is easy to explain but creates O(n) substrings (O(n^2) total copying).
 *  - Better: recurse on a char[] with left/right indices, swapping and moving inward.
 * Time: O(n) (char[] version) | Space: O(n) recursion depth
 */
public final class ReverseStringRecursive {

    private ReverseStringRecursive() {
    }

    /** Optimal recursive version: swap ends of a char[] and recurse inward. */
    public static String reverse(String text) {
        if (text == null) {
            return null;
        }
        char[] chars = text.toCharArray();
        swapEnds(chars, 0, chars.length - 1);
        return new String(chars);
    }

    private static void swapEnds(char[] chars, int left, int right) {
        if (left >= right) {
            return;
        }
        char temp = chars[left];
        chars[left] = chars[right];
        chars[right] = temp;
        swapEnds(chars, left + 1, right - 1);
    }

    /** Classic textbook version: reverse(rest) + first. O(n^2) because of substring copies. */
    public static String reverseSimple(String text) {
        if (text == null || text.length() <= 1) {
            return text;
        }
        return reverseSimple(text.substring(1)) + text.charAt(0);
    }
}
