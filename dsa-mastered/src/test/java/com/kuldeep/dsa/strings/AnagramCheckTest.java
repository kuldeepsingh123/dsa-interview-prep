package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AnagramCheckTest {

    @Test
    void anagrams() {
        assertTrue(AnagramCheck.isAnagram("listen", "silent"));
        assertTrue(AnagramCheck.isAnagram("anagram", "nagaram"));
        assertTrue(AnagramCheck.isAnagramLowercase("listen", "silent"));
        assertTrue(AnagramCheck.isAnagramBySorting("listen", "silent"));
    }

    @Test
    void notAnagrams() {
        assertFalse(AnagramCheck.isAnagram("rat", "car"));
        assertFalse(AnagramCheck.isAnagram("aab", "abb")); // same letters, different counts
        assertFalse(AnagramCheck.isAnagramLowercase("rat", "car"));
        assertFalse(AnagramCheck.isAnagramBySorting("aab", "abb"));
    }

    @Test
    void differentLengths() {
        assertFalse(AnagramCheck.isAnagram("abc", "ab"));
        assertFalse(AnagramCheck.isAnagramLowercase("abc", "ab"));
    }

    @Test
    void caseSensitiveAndNonLetters() {
        assertFalse(AnagramCheck.isAnagram("Listen", "silent"));
        assertTrue(AnagramCheck.isAnagram("a1 b!", "!b 1a"));
    }

    @Test
    void nullAndEmpty() {
        assertFalse(AnagramCheck.isAnagram(null, "a"));
        assertFalse(AnagramCheck.isAnagram("a", null));
        assertTrue(AnagramCheck.isAnagram("", ""));
        assertTrue(AnagramCheck.isAnagramBySorting("", ""));
    }
}
