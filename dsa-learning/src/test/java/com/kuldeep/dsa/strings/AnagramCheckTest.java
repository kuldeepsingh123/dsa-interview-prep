package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("AnagramCheck (LC 242)")
class AnagramCheckTest {

    @Test
    @DisplayName("\"listen\"/\"silent\" and \"anagram\"/\"nagaram\" -> true")
    void anagrams() {
        assertTrue(AnagramCheck.isAnagram("listen", "silent"));
        assertTrue(AnagramCheck.isAnagram("anagram", "nagaram"));
    }

    @Test
    @DisplayName("\"rat\"/\"car\" -> false; \"aab\"/\"abb\" (different counts) -> false")
    void notAnagrams() {
        assertFalse(AnagramCheck.isAnagram("rat", "car"));
        assertFalse(AnagramCheck.isAnagram("aab", "abb")); // same letters, different counts
    }

    @Test
    @DisplayName("different lengths -> false")
    void differentLengths() {
        assertFalse(AnagramCheck.isAnagram("abc", "ab"));
    }

    @Test
    @DisplayName("case-sensitive: \"Listen\"/\"silent\" -> false; symbols count: \"a1 b!\"/\"!b 1a\" -> true")
    void caseSensitiveAndNonLetters() {
        assertFalse(AnagramCheck.isAnagram("Listen", "silent"));
        assertTrue(AnagramCheck.isAnagram("a1 b!", "!b 1a"));
    }

    @Test
    @DisplayName("null -> false; \"\"/\"\" -> true")
    void nullAndEmpty() {
        assertFalse(AnagramCheck.isAnagram(null, "a"));
        assertFalse(AnagramCheck.isAnagram("a", null));
        assertTrue(AnagramCheck.isAnagram("", ""));
    }
}
