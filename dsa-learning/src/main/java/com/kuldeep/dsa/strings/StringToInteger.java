package com.kuldeep.dsa.strings;

/**
 * String to Integer, atoi (LeetCode 8, Medium)
 *
 * Convert a string to a 32-bit signed int:
 *   1. Skip leading spaces (' ' only).
 *   2. Read one optional sign, '+' or '-'.
 *   3. Read digits until a non-digit or the end. No digits means 0.
 *   4. Clamp to [Integer.MIN_VALUE, Integer.MAX_VALUE] if the number is out of range.
 *
 * Example 1:
 *   Input:  "   -42"
 *   Output: -42
 * Example 2:
 *   Input:  "4193 with words"
 *   Output: 4193
 * Example 3:
 *   Input:  "-91283472332"
 *   Output: -2147483648   (clamped)
 *
 * Constraints:
 *   - "+-12", " - 5" and "words and 987" all give 0.
 *   - null or "" returns 0.
 */
public final class StringToInteger {

    private StringToInteger() {
    }

    public static int myAtoi(String text) {
        if(text == null || text.isEmpty()){
            return 0;
        }
        int length = text.length();
        int index = 0;
        while(index < length && text.charAt(index) == ' '){
            index++;
        }

        int sign = 1;
        if(index < length && (text.charAt(index) == '+' || text.charAt(index) == '-')){
            if(text.charAt(index) == '-'){
                sign = -1;
            }
            index++;
        }

        int number = 0;
        while(index < length && Character.isDigit(text.charAt(index))){
            int digit = text.charAt(index) - '0';

            if(number > (Integer.MAX_VALUE - digit)/10){
                return sign == -1? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }

            number = number * 10 + digit;
            index++;
        }

        return number * sign;
    }
}
