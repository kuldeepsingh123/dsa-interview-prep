package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DuplicateCharactersTest {

    @Test
    void findsDuplicatesInFirstSeenOrder() {
        assertEquals(List.of('r', 'g', 'm'), DuplicateCharacters.findDuplicates("programming"));
    }

    @Test
    void ignoresWhitespaceAndIsCaseSensitive() {
        assertEquals(List.of('a'), DuplicateCharacters.findDuplicates("a b a"));
        assertTrue(DuplicateCharacters.findDuplicates("Aa").isEmpty());
    }

    @Test
    void countsCharacters() {
        Map<Character, Integer> counts = DuplicateCharacters.countCharacters("hello");
        assertEquals(2, counts.get('l'));
        assertEquals(1, counts.get('h'));
        assertEquals(List.of('h', 'e', 'l', 'o'), List.copyOf(counts.keySet()));
    }

    @Test
    void edgeCases() {
        assertTrue(DuplicateCharacters.findDuplicates(null).isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("").isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("x").isEmpty());
        assertTrue(DuplicateCharacters.findDuplicates("abc").isEmpty());
        assertEquals(List.of('z'), DuplicateCharacters.findDuplicates("zzzz"));
    }

    @Test
    void bruteForceMatchesOptimal() {
        String text = "Java is a programming language";
        assertEquals(DuplicateCharacters.findDuplicates(text), DuplicateCharacters.findDuplicatesBruteForce(text));
        assertTrue(DuplicateCharacters.findDuplicatesBruteForce(null).isEmpty());
    }
}
