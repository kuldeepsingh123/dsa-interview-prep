package com.kuldeep.dsa.twopointers;

/**
 * Problem: Reverse a character array in place (LeetCode 344), and reverse a String.
 * Example: ['h','e','l','l','o'] -> ['o','l','l','e','h'] ; "hello" -> "olleh"
 * Pattern: Two pointers (converging)
 * Approach:
 *  - Strings are immutable in Java, so work on a char[].
 *  - Swap characters at left and right, move both inward until they meet.
 *  - For a String: convert to char[], reverse in place, build a new String.
 * Time: O(n) | Space: O(1) for char[], O(n) for String (new object required)
 */
public final class ReverseString {

    private ReverseString() {
    }

    /** In-place reversal of a char array (LeetCode 344). */
    public static void reverse(char[] chars) {
        if (chars == null) {
            return;
        }
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
    }

    /** Returns the reversed String; null stays null. */
    public static String reverse(String text) {
        if (text == null) {
            return null;
        }
        char[] chars = text.toCharArray();
        reverse(chars);
        return new String(chars);
    }
}
