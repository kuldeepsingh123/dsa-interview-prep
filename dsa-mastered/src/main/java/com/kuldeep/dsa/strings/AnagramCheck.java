package com.kuldeep.dsa.strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two strings are anagrams if one is a rearrangement of the other
 *          (same characters, same counts). Return true if they are. (LeetCode 242)
 * Example: "listen", "silent" -> true ; "rat", "car" -> false
 * Pattern: Hashing / frequency counting
 * Approach:
 *  - Different lengths can never be anagrams: return false early.
 *  - Count characters of the first string up and the second string down in one map.
 *  - If every count ends at zero, the strings are anagrams.
 *  - Sorting both strings and comparing is the simpler O(n log n) alternative.
 * Time: O(n) | Space: O(k), k = number of distinct characters
 */
public final class AnagramCheck {

    private AnagramCheck() {
    }

    /** Optimal: one frequency map, works for any characters (case-sensitive). */
    public static boolean isAnagram(String first, String second) {
        if (first == null || second == null || first.length() != second.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            counts.merge(first.charAt(i), 1, Integer::sum);
            counts.merge(second.charAt(i), -1, Integer::sum);
        }
        for (int count : counts.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    /** Interview favourite when input is lowercase a-z only: a fixed int[26]. */
    public static boolean isAnagramLowercase(String first, String second) {
        if (first == null || second == null || first.length() != second.length()) {
            return false;
        }
        int[] counts = new int[26];
        for (int i = 0; i < first.length(); i++) {
            counts[first.charAt(i) - 'a']++;
            counts[second.charAt(i) - 'a']--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    /** Simple version: sort both and compare. O(n log n). */
    public static boolean isAnagramBySorting(String first, String second) {
        if (first == null || second == null || first.length() != second.length()) {
            return false;
        }
        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}
