package com.kuldeep.dsa.math;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: An Armstrong (narcissistic) number equals the sum of its digits, each raised
 *          to the power of the number of digits. Check whether n is one. (LeetCode 1134)
 * Example: 153 = 1^3 + 5^3 + 3^3 -> true ; 9474 = 9^4 + 4^4 + 7^4 + 4^4 -> true ; 123 -> false
 * Pattern: Math (digit extraction)
 * Approach:
 *  - Count digits k (loop dividing by 10).
 *  - Extract each digit with n % 10, add digit^k, then n /= 10.
 *  - Use long for the sum and an integer power loop (no floating point Math.pow errors).
 *  - Negative numbers are not Armstrong numbers.
 * Time: O(d^2) for d digits (tiny: d <= 10 for int) | Space: O(1)
 */
public final class ArmstrongNumber {

    private ArmstrongNumber() {
    }

    public static boolean isArmstrong(int number) {
        if (number < 0) {
            return false;
        }
        int digits = countDigits(number);
        long sum = 0;
        int remaining = number;
        while (remaining > 0) {
            int digit = remaining % 10;
            sum += power(digit, digits);
            remaining /= 10;
        }
        return sum == number;
    }

    /** All Armstrong numbers in [from, to]. */
    public static List<Integer> armstrongNumbersInRange(int from, int to) {
        List<Integer> result = new ArrayList<>();
        for (int n = Math.max(0, from); n <= to && n >= 0; n++) {
            if (isArmstrong(n)) {
                result.add(n);
            }
            if (n == Integer.MAX_VALUE) {
                break;
            }
        }
        return result;
    }

    private static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    private static long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
