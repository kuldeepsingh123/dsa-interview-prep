package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("FirstNonRepeatingCharacter (LC 387)")
class FirstNonRepeatingCharacterTest {

    @Test
    @DisplayName("\"leetcode\" -> 0, \"loveleetcode\" -> 2")
    void findsFirstUnique() {
        assertEquals(0, FirstNonRepeatingCharacter.firstUniqueCharIndex("leetcode"));
        assertEquals(2, FirstNonRepeatingCharacter.firstUniqueCharIndex("loveleetcode"));
    }

    @Test
    @DisplayName("\"aabbc\" -> 4 (unique character at the end)")
    void uniqueAtEnd() {
        assertEquals(4, FirstNonRepeatingCharacter.firstUniqueCharIndex("aabbc"));
    }

    @Test
    @DisplayName("\"aabb\" -> -1")
    void noneUnique() {
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex("aabb"));
    }

    @Test
    @DisplayName("null / \"\" -> -1; \"z\" -> 0; case-sensitive \"Aa A\" -> 1")
    void edgeCases() {
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex(null));
        assertEquals(-1, FirstNonRepeatingCharacter.firstUniqueCharIndex(""));
        assertEquals(0, FirstNonRepeatingCharacter.firstUniqueCharIndex("z"));
        assertEquals(1, FirstNonRepeatingCharacter.firstUniqueCharIndex("Aa A")); // case-sensitive
    }

}
