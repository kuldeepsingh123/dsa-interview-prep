package com.kuldeep.dsa.math;

/**
 * Problem: Reverse the digits of a 32-bit signed integer. If the result overflows
 *          the int range, return 0. (LeetCode 7)
 * Example: 123 -> 321 ; -123 -> -321 ; 120 -> 21 ; 1534236469 -> 0 (overflow)
 * Pattern: Math (digit pop / push)
 * Approach:
 *  - Pop the last digit with n % 10 (Java keeps the sign, so negatives just work).
 *  - Before pushing (result * 10 + digit), check it stays inside [MIN_VALUE, MAX_VALUE].
 *  - Checking first means we never actually overflow.
 *  - Alternative: accumulate in long and compare at the end.
 * Time: O(log10 n) | Space: O(1)
 */
public final class ReverseNumber {

    private ReverseNumber() {
    }

    /** Optimal: int arithmetic with an overflow check before every push. */
    public static int reverse(int number) {
        int result = 0;
        while (number != 0) {
            int digit = number % 10;
            number /= 10;
            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                return 0;
            }
            if (result < Integer.MIN_VALUE / 10
                    || (result == Integer.MIN_VALUE / 10 && digit < Integer.MIN_VALUE % 10)) {
                return 0;
            }
            result = result * 10 + digit;
        }
        return result;
    }

    /** Alternative: build the reversed value in a long, then range-check once. */
    public static int reverseUsingLong(int number) {
        long result = 0;
        while (number != 0) {
            result = result * 10 + number % 10;
            number /= 10;
        }
        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            return 0;
        }
        return (int) result;
    }
}
