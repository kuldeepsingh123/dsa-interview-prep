package com.kuldeep.dsa.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Problem: Find the length of the longest substring that has no repeating characters.
 *          (LeetCode 3)
 * Example: "abcabcbb" -> 3 ("abc") ; "bbbbb" -> 1 ; "pwwkew" -> 3 ("wke")
 * Pattern: Sliding window (variable size)
 * Approach:
 *  - Window is [start, end]; expand end one character at a time.
 *  - Remember the last index where each character was seen.
 *  - If the current char was seen inside the window, jump start to just past that index.
 *  - Track the maximum window length. Start never moves backwards.
 * Time: O(n) | Space: O(k), k = distinct characters
 */
public final class LongestSubstringWithoutRepeating {

    private LongestSubstringWithoutRepeating() {
    }

    /** Optimal: sliding window with last-seen index map. */
    public static int lengthOfLongestSubstring(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0;
        int longest = 0;
        for (int end = 0; end < text.length(); end++) {
            char current = text.charAt(end);
            Integer previousIndex = lastSeen.get(current);
            if (previousIndex != null && previousIndex >= start) {
                start = previousIndex + 1;
            }
            lastSeen.put(current, end);
            longest = Math.max(longest, end - start + 1);
        }
        return longest;
    }

    /** Returns the longest substring itself (first one if there is a tie). */
    public static String longestSubstring(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0;
        int bestStart = 0;
        int bestLength = 0;
        for (int end = 0; end < text.length(); end++) {
            char current = text.charAt(end);
            Integer previousIndex = lastSeen.get(current);
            if (previousIndex != null && previousIndex >= start) {
                start = previousIndex + 1;
            }
            lastSeen.put(current, end);
            if (end - start + 1 > bestLength) {
                bestLength = end - start + 1;
                bestStart = start;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    /** Brute force: from every start, extend until a repeat appears. O(n^2). */
    public static int lengthOfLongestSubstringBruteForce(String text) {
        if (text == null) {
            return 0;
        }
        int longest = 0;
        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();
            for (int end = start; end < text.length(); end++) {
                if (!seen.add(text.charAt(end))) {
                    break;
                }
                longest = Math.max(longest, end - start + 1);
            }
        }
        return longest;
    }
}
