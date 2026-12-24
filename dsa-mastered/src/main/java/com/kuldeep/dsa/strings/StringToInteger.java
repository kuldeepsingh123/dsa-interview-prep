package com.kuldeep.dsa.strings;

/**
 * Problem: Implement atoi: convert a string to a 32-bit signed int. Skip leading spaces,
 *          read an optional sign, read digits until a non-digit, clamp to the int range. (LeetCode 8)
 * Example: "   -42" -> -42 ; "4193 with words" -> 4193 ; "-91283472332" -> Integer.MIN_VALUE
 * Pattern: String parsing / simulation
 * Approach:
 *  - Skip leading spaces, then read one optional '+' or '-'.
 *  - Build the number digit by digit: result = result * 10 + digit.
 *  - Before each step, check whether it would pass Integer.MAX_VALUE; if so clamp
 *    (to MAX_VALUE or MIN_VALUE depending on the sign).
 *  - Stop at the first non-digit character; no digits at all gives 0.
 * Time: O(n) | Space: O(1)
 */
public final class StringToInteger {

    private StringToInteger() {
    }

    public static int myAtoi(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        int index = 0;
        int length = text.length();

        while (index < length && text.charAt(index) == ' ') {
            index++;
        }

        int sign = 1;
        if (index < length && (text.charAt(index) == '+' || text.charAt(index) == '-')) {
            if (text.charAt(index) == '-') {
                sign = -1;
            }
            index++;
        }

        int result = 0;
        while (index < length && Character.isDigit(text.charAt(index))) {
            int digit = text.charAt(index) - '0';
            // Would result * 10 + digit exceed Integer.MAX_VALUE?
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            result = result * 10 + digit;
            index++;
        }
        return sign * result;
    }
}
