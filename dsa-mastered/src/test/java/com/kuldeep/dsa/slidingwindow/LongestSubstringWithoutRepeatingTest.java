package com.kuldeep.dsa.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingTest {

    @Test
    void classicExamples() {
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    void startMustNotMoveBackwards() {
        // 'a' was last seen before the window start; the window must not shrink back.
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abbac"));
        assertEquals(2, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abba"));
        assertEquals(5, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("tmmzuxt"));
    }

    @Test
    void returnsTheSubstring() {
        assertEquals("abc", LongestSubstringWithoutRepeating.longestSubstring("abcabcbb"));
        assertEquals("wke", LongestSubstringWithoutRepeating.longestSubstring("pwwkew"));
        assertEquals("", LongestSubstringWithoutRepeating.longestSubstring(""));
    }

    @Test
    void edgeCases() {
        assertEquals(0, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(null));
        assertEquals(0, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(""));
        assertEquals(1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(" "));
        assertEquals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("a b"));
    }

    @Test
    void bruteForceMatches() {
        for (String text : new String[] {"abcabcbb", "bbbbb", "pwwkew", "", "abba", "dvdf"}) {
            assertEquals(LongestSubstringWithoutRepeating.lengthOfLongestSubstring(text),
                    LongestSubstringWithoutRepeating.lengthOfLongestSubstringBruteForce(text));
        }
    }
}
