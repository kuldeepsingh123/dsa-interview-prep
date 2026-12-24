package com.kuldeep.dsa.math;

/**
 * Problem: Return true if an integer reads the same backwards as forwards,
 *          without converting it to a string. (LeetCode 9)
 * Example: 121 -> true ; -121 -> false ; 10 -> false
 * Pattern: Math (reverse half of the number)
 * Approach:
 *  - Negative numbers and numbers ending in 0 (except 0 itself) cannot be palindromes.
 *  - Pop digits from the end into 'reversedHalf' until it is >= the remaining number.
 *  - Even digits: number == reversedHalf. Odd digits: number == reversedHalf / 10.
 *  - Reversing only half means the reversed value can never overflow.
 * Time: O(log10 n) | Space: O(1)
 */
public final class PalindromeNumber {

    private PalindromeNumber() {
    }

    /** Optimal: reverse only the second half. */
    public static boolean isPalindrome(int number) {
        if (number < 0 || (number % 10 == 0 && number != 0)) {
            return false;
        }
        int reversedHalf = 0;
        while (number > reversedHalf) {
            reversedHalf = reversedHalf * 10 + number % 10;
            number /= 10;
        }
        return number == reversedHalf || number == reversedHalf / 10;
    }

    /** Full reversal in long (avoids overflow, e.g. for 2147483647). */
    public static boolean isPalindromeFullReverse(int number) {
        if (number < 0) {
            return false;
        }
        long reversed = 0;
        int remaining = number;
        while (remaining > 0) {
            reversed = reversed * 10 + remaining % 10;
            remaining /= 10;
        }
        return reversed == number;
    }
}
