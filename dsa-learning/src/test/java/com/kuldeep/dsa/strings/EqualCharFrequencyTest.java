package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("EqualCharFrequency (LC 1941)")
class EqualCharFrequencyTest {

    @Test
    @DisplayName("\"aabbcc\", \"xyzxyz\", \"abacbc\" -> true")
    void equalFrequencies() {
        assertTrue(EqualCharFrequency.areOccurrencesEqual("aabbcc"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("xyzxyz"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("abacbc"));
    }

    @Test
    @DisplayName("\"aabbc\", \"aaabb\" -> false")
    void unequalFrequencies() {
        assertFalse(EqualCharFrequency.areOccurrencesEqual("aabbc"));
        assertFalse(EqualCharFrequency.areOccurrencesEqual("aaabb"));
    }

    @Test
    @DisplayName("\"a\", \"aaaa\", \"\" -> true")
    void singleCharacterAndEmpty() {
        assertTrue(EqualCharFrequency.areOccurrencesEqual("a"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("aaaa"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual(""));
    }

    @Test
    @DisplayName("null or a non-lowercase character -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> EqualCharFrequency.areOccurrencesEqual(null));
        assertThrows(IllegalArgumentException.class, () -> EqualCharFrequency.areOccurrencesEqual("aA"));
    }
}
