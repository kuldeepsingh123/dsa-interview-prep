package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerfectNumberTest {

    @Test
    void perfectNumbers() {
        assertTrue(PerfectNumber.isPerfect(6));
        assertTrue(PerfectNumber.isPerfect(28));
        assertTrue(PerfectNumber.isPerfect(496));
        assertTrue(PerfectNumber.isPerfect(8128));
        assertTrue(PerfectNumber.isPerfect(33550336));
    }

    @Test
    void notPerfect() {
        assertFalse(PerfectNumber.isPerfect(12));
        assertFalse(PerfectNumber.isPerfect(16)); // perfect square: 4 counted once
        assertFalse(PerfectNumber.isPerfect(Integer.MAX_VALUE));
    }

    @Test
    void edgeCases() {
        assertFalse(PerfectNumber.isPerfect(1));
        assertFalse(PerfectNumber.isPerfect(0));
        assertFalse(PerfectNumber.isPerfect(-6));
    }

    @Test
    void bruteForceMatches() {
        for (int n = -2; n <= 1000; n++) {
            assertEquals(PerfectNumber.isPerfectBruteForce(n), PerfectNumber.isPerfect(n));
        }
    }
}
