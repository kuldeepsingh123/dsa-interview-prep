package com.kuldeep.dsa.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Find the first character in a string that does not repeat and return its
 *          index, or -1 if every character repeats. (LeetCode 387)
 * Example: "leetcode" -> 0 ; "loveleetcode" -> 2 ; "aabb" -> -1
 * Pattern: Hashing / two-pass frequency count
 * Approach:
 *  - Pass 1: count every character.
 *  - Pass 2: walk the string again in order; the first char with count 1 is the answer.
 *  - Two passes are needed because a char may only reveal itself as repeated later.
 *  - Brute force checks each char against all others.
 * Time: O(n) | Space: O(k), k = distinct characters
 */
public final class FirstNonRepeatingCharacter {

    private FirstNonRepeatingCharacter() {
    }

    /** Optimal: two passes over the string with a frequency map. Returns -1 if none. */
    public static int firstUniqueCharIndex(String text) {
        if (text == null || text.isEmpty()) {
            return -1;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (char ch : text.toCharArray()) {
            counts.merge(ch, 1, Integer::sum);
        }
        for (int i = 0; i < text.length(); i++) {
            if (counts.get(text.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    /** Convenience: returns the character itself, or null if every character repeats. */
    public static Character firstUniqueChar(String text) {
        int index = firstUniqueCharIndex(text);
        return index == -1 ? null : text.charAt(index);
    }

    /** Brute force: for each character, scan the whole string. O(n^2). */
    public static int firstUniqueCharIndexBruteForce(String text) {
        if (text == null) {
            return -1;
        }
        for (int i = 0; i < text.length(); i++) {
            boolean repeated = false;
            for (int j = 0; j < text.length(); j++) {
                if (i != j && text.charAt(i) == text.charAt(j)) {
                    repeated = true;
                    break;
                }
            }
            if (!repeated) {
                return i;
            }
        }
        return -1;
    }
}
