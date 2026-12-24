package com.kuldeep.dsa.math;

/**
 * Problem: Given two binary strings, return their sum as a binary string. (LeetCode 67)
 * Example: "11" + "1" -> "100" ; "1010" + "1011" -> "10101"
 * Pattern: Math simulation (grade-school addition, right to left)
 * Approach:
 *  - Walk both strings from the last character, carrying as in decimal addition.
 *  - sum = bitA + bitB + carry; append sum % 2, carry = sum / 2.
 *  - Keep going while either string has digits or a carry remains.
 *  - Reverse the builder at the end. Never parse to int/long: inputs can be very long.
 * Time: O(max(m, n)) | Space: O(max(m, n))
 */
public final class AddBinaryString {

    private AddBinaryString() {
    }

    public static String addBinary(String a, String b) {
        validate(a);
        validate(b);
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }
            result.append(sum % 2);
            carry = sum / 2;
        }
        // Remove leading zeros such as "00" + "0", keeping at least one digit.
        while (result.length() > 1 && result.charAt(result.length() - 1) == '0') {
            result.deleteCharAt(result.length() - 1);
        }
        return result.reverse().toString();
    }

    private static void validate(String binary) {
        if (binary == null || binary.isEmpty()) {
            throw new IllegalArgumentException("Binary string must not be null or empty");
        }
        for (char ch : binary.toCharArray()) {
            if (ch != '0' && ch != '1') {
                throw new IllegalArgumentException("Not a binary string: " + binary);
            }
        }
    }
}
