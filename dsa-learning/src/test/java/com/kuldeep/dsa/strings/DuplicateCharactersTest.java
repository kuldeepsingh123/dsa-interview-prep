package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("DuplicateCharacters")
class DuplicateCharactersTest {

    @Test
    @DisplayName("\"programming\" -> [r, g, m] (first-seen order)")
    void findsDuplicatesInFirstSeenOrder() {
        assertEquals(List.of('r', 'g', 'm'), DuplicateCharacters.findDuplicates("programming"));
    }

    @Test
    @DisplayName("whitespace ignored: \"a b a\" -> [a]; case-sensitive: \"Aa\" -> []")
    void ignoresWhitespaceAndIsCaseSensitive() {
        assertEquals(List.of('a'), DuplicateCharacters.findDuplicates("a b a"));
        assertTrue(DuplicateCharacters.findDuplicates("Aa").isEmpty());
    }

    @Test
    @DisplayName("null, \"\", \"x\", \"abc\" -> []; \"zzzz\" -> [z]")
    void edgeCases() {
        assertTrue(DuplicateCharacters.findDuplicates(null).isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("").isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("x").isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("abc").isEmpty());
        assertEquals(List.of('z'), DuplicateCharacters.findDuplicates("zzzz"));
    }

}
