package com.kuldeep.dsa.strings;

/**
 * Problem: Return true if every character that appears in the string appears the
 *          same number of times. Input is lowercase a-z. (LeetCode 1941)
 * Example: "aabbcc" -> true ; "aabbc" -> false ; "xyzxyz" -> true
 * Pattern: Hashing / frequency counting
 * Approach:
 *  - Count each letter in an int[26].
 *  - Take the first non-zero count as the expected frequency.
 *  - Any other non-zero count that differs means the answer is false.
 *  - Letters with count 0 never appeared, so they are skipped.
 * Time: O(n) | Space: O(1) (fixed 26-slot array)
 */
public final class EqualCharFrequency {

    private EqualCharFrequency() {
    }

    /** An empty string is treated as true (no character breaks the rule). */
    public static boolean areOccurrencesEqual(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        int[] frequency = new int[26];
        for (char ch : text.toCharArray()) {
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("Only lowercase letters a-z are supported: " + ch);
            }
            frequency[ch - 'a']++;
        }

        int expected = 0;
        for (int count : frequency) {
            if (count == 0) {
                continue;
            }
            if (expected == 0) {
                expected = count;
            } else if (count != expected) {
                return false;
            }
        }
        return true;
    }
}
