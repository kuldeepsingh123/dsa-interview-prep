package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("GCD and LCM")
class GCDTest {

    @Test
    @DisplayName("gcd(48,18) = gcd(18,48) = 6; gcd(17,5) = 1")
    void gcdBasics() {
        assertEquals(6, GCD.gcd(48, 18));
        assertEquals(6, GCD.gcd(18, 48));
        assertEquals(1, GCD.gcd(17, 5));
    }

    @Test
    @DisplayName("gcd(0,5) = gcd(5,0) = 5; gcd(0,0) = 0; negatives give a positive gcd")
    void zerosAndNegatives() {
        assertEquals(5, GCD.gcd(0, 5));
        assertEquals(5, GCD.gcd(5, 0));
        assertEquals(0, GCD.gcd(0, 0));
        assertEquals(6, GCD.gcd(-48, 18));
        assertEquals(6, GCD.gcd(-48, -18));
    }

    @Test
    @DisplayName("gcd(Integer.MIN_VALUE, 0) = 2147483648; gcd(MIN_VALUE, 6) = 2")
    void intMinValueDoesNotOverflow() {
        assertEquals(2147483648L, GCD.gcd(Integer.MIN_VALUE, 0));
        assertEquals(2, GCD.gcd(Integer.MIN_VALUE, 6));
    }

    @Test
    @DisplayName("lcm(4,6) = 12; lcm(0,6) = 0; lcm(-4,6) = 12; large lcm does not overflow")
    void lcm() {
        assertEquals(12, GCD.lcm(4, 6));
        assertEquals(0, GCD.lcm(0, 6));
        assertEquals(12, GCD.lcm(-4, 6));
        // Would overflow int: 2147483647 * 2147483646
        assertEquals(2147483647L * 2147483646L, GCD.lcm(Integer.MAX_VALUE, Integer.MAX_VALUE - 1));
    }

}
