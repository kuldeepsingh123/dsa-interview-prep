package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PerfectNumber (LC 507)")
class PerfectNumberTest {

    @Test
    @DisplayName("6, 28, 496, 8128 and 33550336 are perfect")
    void perfectNumbers() {
        assertTrue(PerfectNumber.isPerfect(6));
        assertTrue(PerfectNumber.isPerfect(28));
        assertTrue(PerfectNumber.isPerfect(496));
        assertTrue(PerfectNumber.isPerfect(8128));
        assertTrue(PerfectNumber.isPerfect(33550336));
    }

    @Test
    @DisplayName("12, 16 (perfect square) and MAX_VALUE are not")
    void notPerfect() {
        assertFalse(PerfectNumber.isPerfect(12));
        assertFalse(PerfectNumber.isPerfect(16)); // perfect square: 4 counted once
        assertFalse(PerfectNumber.isPerfect(Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("1, 0 and -6 are not perfect")
    void edgeCases() {
        assertFalse(PerfectNumber.isPerfect(1));
        assertFalse(PerfectNumber.isPerfect(0));
        assertFalse(PerfectNumber.isPerfect(-6));
    }

}
