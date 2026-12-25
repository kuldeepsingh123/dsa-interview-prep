package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("LongestSubstringWithoutRepeating (LC 3)")
class LongestSubstringWithoutRepeatingTest {

    @Test
    @DisplayName("\"abcabcbb\" -> 3, \"bbbbb\" -> 1, \"pwwkew\" -> 3")
    void classicExamples() {
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    @DisplayName("\"abbac\" -> 3, \"abba\" -> 2, \"tmmzuxt\" -> 5 (window start never moves back)")
    void startMustNotMoveBackwards() {
        // 'a' was last seen before the window start; the window must not shrink back.
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abbac"));
        assertEquals(2, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abba"));
        assertEquals(5, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("tmmzuxt"));
    }

    @Test
    @DisplayName("longestSubstring: \"abcabcbb\" -> \"abc\", \"pwwkew\" -> \"wke\", \"\" -> \"\"")
    void returnsTheSubstring() {
        assertEquals("abc", LongestSubstringWithoutRepeating.longestSubstring("abcabcbb"));
        assertEquals("wke", LongestSubstringWithoutRepeating.longestSubstring("pwwkew"));
        assertEquals("", LongestSubstringWithoutRepeating.longestSubstring(""));
    }

    @Test
    @DisplayName("null / \"\" -> 0; \" \" -> 1; \"a b\" -> 3")
    void edgeCases() {
        assertEquals(0, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(null));
        assertEquals(0, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(""));
        assertEquals(1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(" "));
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("a b"));
    }

}
