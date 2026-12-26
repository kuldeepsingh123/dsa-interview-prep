package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("424. Longest Repeating Character Replacement (Medium)")
class LongestRepeatingCharacterReplacementTest {

    @Test
    @DisplayName("s \"ABAB\", k 2 -> 4")
    void example1() {
        assertEquals(4, LongestRepeatingCharacterReplacement.characterReplacement("ABAB", 2));
    }

    @Test
    @DisplayName("s \"AABABBA\", k 1 -> 4 (\"AABA\" -> \"AAAA\")")
    void example2() {
        assertEquals(4, LongestRepeatingCharacterReplacement.characterReplacement("AABABBA", 1));
    }

    @Test
    @DisplayName("k 0 -> longest run of one letter")
    void kZero() {
        assertEquals(3, LongestRepeatingCharacterReplacement.characterReplacement("AABBBCC", 0));
    }

    @Test
    @DisplayName("k >= length -> whole string")
    void kCoversWholeString() {
        assertEquals(3, LongestRepeatingCharacterReplacement.characterReplacement("ABC", 3));
    }

    @Test
    @DisplayName("single character -> 1")
    void singleCharacter() {
        assertEquals(1, LongestRepeatingCharacterReplacement.characterReplacement("Z", 0));
    }

    @Test
    @DisplayName("all the same letter -> whole string")
    void allSameLetter() {
        assertEquals(5, LongestRepeatingCharacterReplacement.characterReplacement("AAAAA", 0));
    }

    @Test
    @DisplayName("s \"ABCCCCDE\", k 1 -> 5")
    void bestWindowInTheMiddle() {
        assertEquals(5, LongestRepeatingCharacterReplacement.characterReplacement("ABCCCCDE", 1));
    }
}
