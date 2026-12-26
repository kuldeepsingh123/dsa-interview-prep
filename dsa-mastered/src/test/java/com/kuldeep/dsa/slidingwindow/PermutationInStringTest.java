package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PermutationInStringTest {

    @Test
    void example1() {
        assertTrue(PermutationInString.checkInclusion("ab", "eidbaooo"));
    }

    @Test
    void example2() {
        assertFalse(PermutationInString.checkInclusion("ab", "eidboaoo"));
    }

    @Test
    void s1LongerThanS2() {
        assertFalse(PermutationInString.checkInclusion("abc", "ab"));
    }

    @Test
    void matchAtStartAndEnd() {
        assertTrue(PermutationInString.checkInclusion("abc", "bcaxyz"));
        assertTrue(PermutationInString.checkInclusion("abc", "xyzcab"));
    }

    @Test
    void equalStrings() {
        assertTrue(PermutationInString.checkInclusion("adc", "dca"));
    }

    @Test
    void repeatedLetters() {
        assertTrue(PermutationInString.checkInclusion("aab", "xbaay"));
        assertFalse(PermutationInString.checkInclusion("aab", "xabby"));
    }

    @Test
    void sameLettersNotContiguous() {
        assertFalse(PermutationInString.checkInclusion("hello", "ooolleoooleh"));
    }

    @Test
    void singleCharacter() {
        assertTrue(PermutationInString.checkInclusion("a", "bca"));
        assertFalse(PermutationInString.checkInclusion("a", "bcd"));
    }
}
