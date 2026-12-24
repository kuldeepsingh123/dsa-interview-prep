package com.kuldeep.dsa.strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EqualCharFrequencyTest {

    @Test
    void equalFrequencies() {
        assertTrue(EqualCharFrequency.areOccurrencesEqual("aabbcc"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("xyzxyz"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("abacbc"));
    }

    @Test
    void unequalFrequencies() {
        assertFalse(EqualCharFrequency.areOccurrencesEqual("aabbc"));
        assertFalse(EqualCharFrequency.areOccurrencesEqual("aaabb"));
    }

    @Test
    void singleCharacterAndEmpty() {
        assertTrue(EqualCharFrequency.areOccurrencesEqual("a"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual("aaaa"));
        assertTrue(EqualCharFrequency.areOccurrencesEqual(""));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> EqualCharFrequency.areOccurrencesEqual(null));
        assertThrows(IllegalArgumentException.class, () -> EqualCharFrequency.areOccurrencesEqual("aA"));
    }
}
