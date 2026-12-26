package com.kuldeep.dsa.slidingwindow;

import java.util.Arrays;

/**
 * 567. Permutation in String (Medium): https://leetcode.com/problems/permutation-in-string/
 *
 * Given two strings s1 and s2, return true if s2 contains a permutation of s1, i.e. one of
 * s1's permutations is a substring of s2.
 *
 * Example 1: Input: s1 = "ab", s2 = "eidbaooo"  Output: true  Explanation: "ba" is in s2
 * Example 2: Input: s1 = "ab", s2 = "eidboaoo"  Output: false
 *
 * Constraints: 1 <= s1.length, s2.length <= 10^4; s1 and s2 consist of lowercase English letters
 *
 * Approach: Fixed-size sliding window of length s1.length() over s2 with two letter-count
 * arrays; slide one character at a time and compare the counts (26 entries, so O(1) per step).
 * Time: O(26 * n) = O(n)  Space: O(1)
 */
public final class PermutationInString {

    private PermutationInString() {
    }

    public static boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        if (n > s2.length()) {
            return false;
        }
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < n; i++) {
            need[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }
        for (int i = n; i < s2.length(); i++) {
            if (Arrays.equals(need, window)) {
                return true;
            }
            window[s2.charAt(i) - 'a']++;     // character entering on the right
            window[s2.charAt(i - n) - 'a']--; // character leaving on the left
        }
        return Arrays.equals(need, window); // the last window is checked after the loop
    }
}
