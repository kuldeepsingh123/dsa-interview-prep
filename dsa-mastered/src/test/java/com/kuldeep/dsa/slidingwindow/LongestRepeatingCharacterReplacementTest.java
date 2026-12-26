package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LongestRepeatingCharacterReplacementTest {

    @Test
    void example1() {
        assertEquals(4, LongestRepeatingCharacterReplacement.characterReplacement("ABAB", 2));
    }

    @Test
    void example2() {
        assertEquals(4, LongestRepeatingCharacterReplacement.characterReplacement("AABABBA", 1));
    }

    @Test
    void kZero() {
        assertEquals(3, LongestRepeatingCharacterReplacement.characterReplacement("AABBBCC", 0));
    }

    @Test
    void kCoversWholeString() {
        assertEquals(3, LongestRepeatingCharacterReplacement.characterReplacement("ABC", 3));
    }

    @Test
    void singleCharacter() {
        assertEquals(1, LongestRepeatingCharacterReplacement.characterReplacement("Z", 0));
    }

    @Test
    void allSameLetter() {
        assertEquals(5, LongestRepeatingCharacterReplacement.characterReplacement("AAAAA", 0));
    }

    @Test
    void bestWindowInTheMiddle() {
        assertEquals(5, LongestRepeatingCharacterReplacement.characterReplacement("ABCCCCDE", 1));
    }
}
