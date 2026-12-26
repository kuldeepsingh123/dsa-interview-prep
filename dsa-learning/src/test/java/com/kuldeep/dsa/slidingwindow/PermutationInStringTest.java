package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("567. Permutation in String (Medium)")
class PermutationInStringTest {

    @Test
    @DisplayName("s1 \"ab\", s2 \"eidbaooo\" -> true (\"ba\")")
    void example1() {
        assertTrue(PermutationInString.checkInclusion("ab", "eidbaooo"));
    }

    @Test
    @DisplayName("s1 \"ab\", s2 \"eidboaoo\" -> false")
    void example2() {
        assertFalse(PermutationInString.checkInclusion("ab", "eidboaoo"));
    }

    @Test
    @DisplayName("s1 longer than s2 -> false")
    void s1LongerThanS2() {
        assertFalse(PermutationInString.checkInclusion("abc", "ab"));
    }

    @Test
    @DisplayName("match in the first and in the last window")
    void matchAtStartAndEnd() {
        assertTrue(PermutationInString.checkInclusion("abc", "bcaxyz"));
        assertTrue(PermutationInString.checkInclusion("abc", "xyzcab"));
    }

    @Test
    @DisplayName("s1 is itself a permutation of s2 -> true")
    void equalStrings() {
        assertTrue(PermutationInString.checkInclusion("adc", "dca"));
    }

    @Test
    @DisplayName("letter counts must match, not just letters")
    void repeatedLetters() {
        assertTrue(PermutationInString.checkInclusion("aab", "xbaay"));
        assertFalse(PermutationInString.checkInclusion("aab", "xabby"));
    }

    @Test
    @DisplayName("s1 \"hello\", s2 \"ooolleoooleh\" -> false")
    void sameLettersNotContiguous() {
        assertFalse(PermutationInString.checkInclusion("hello", "ooolleoooleh"));
    }

    @Test
    @DisplayName("single character")
    void singleCharacter() {
        assertTrue(PermutationInString.checkInclusion("a", "bca"));
        assertFalse(PermutationInString.checkInclusion("a", "bcd"));
    }
}
