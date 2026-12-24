package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class FirstNonRepeatingCharacterTest {

    @Test
    void findsFirstUnique() {
        assertEquals(0, FirstNonRepeatingCharacter.firstUniqueCharIndex("leetcode"));
        assertEquals(2, FirstNonRepeatingCharacter.firstUniqueCharIndex("loveleetcode"));
        assertEquals('v', FirstNonRepeatingCharacter.firstUniqueChar("loveleetcode"));
    }

    @Test
    void uniqueAtEnd() {
        assertEquals(4, FirstNonRepeatingCharacter.firstUniqueCharIndex("aabbc"));
    }

    @Test
    void noneUnique() {
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex("aabb"));
        assertNull(FirstNonRepeatingCharacter.firstUniqueChar("aabb"));
    }

    @Test
    void edgeCases() {
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex(null));
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex(""));
        assertEquals(0, FirstNonRepeatingCharacter.firstUniqueCharIndex("z"));
        assertEquals(1, FirstNonRepeatingCharacter.firstUniqueCharIndex("Aa A")); // case-sensitive
    }

    @Test
    void bruteForceMatchesOptimal() {
        for (String text : new String[] {"leetcode", "loveleetcode", "aabb", "x", "swiss"}) {
            assertEquals(FirstNonRepeatingCharacter.firstUniqueCharIndex(text),
                    FirstNonRepeatingCharacter.firstUniqueCharIndexBruteForce(text));
        }
    }
}
