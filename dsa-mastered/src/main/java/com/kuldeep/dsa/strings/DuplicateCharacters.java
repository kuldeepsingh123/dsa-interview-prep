package com.kuldeep.dsa.strings;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem: Find the characters that occur more than once in a string, in the order
 *          they first appear. Whitespace is ignored; comparison is case-sensitive.
 * Example: "programming" -> [r, g, m]
 * Pattern: Hashing / frequency counting
 * Approach:
 *  - Count each character in a LinkedHashMap (keeps insertion order).
 *  - Skip whitespace so "a b a" reports only 'a'.
 *  - Collect every character whose count is greater than 1.
 *  - Brute force: for each char, scan the rest of the string.
 * Time: O(n) | Space: O(k), k = distinct characters
 */
public final class DuplicateCharacters {

    private DuplicateCharacters() {
    }

    /** Optimal: frequency map, then filter counts > 1. */
    public static List<Character> findDuplicates(String text) {
        List<Character> duplicates = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            return duplicates;
        }
        Map<Character, Integer> counts = countCharacters(text);
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }

    /** Character -> occurrence count, in first-seen order, whitespace skipped. */
    public static Map<Character, Integer> countCharacters(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        if (text == null) {
            return counts;
        }
        for (char ch : text.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            }
            counts.merge(ch, 1, Integer::sum);
        }
        return counts;
    }

    /** Brute force: nested loops. O(n^2). */
    public static List<Character> findDuplicatesBruteForce(String text) {
        List<Character> duplicates = new ArrayList<>();
        if (text == null) {
            return duplicates;
        }
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (Character.isWhitespace(current) || duplicates.contains(current)) {
                continue;
            }
            for (int j = i + 1; j < text.length(); j++) {
                if (text.charAt(j) == current) {
                    duplicates.add(current);
                    break;
                }
            }
        }
        return duplicates;
    }
}
