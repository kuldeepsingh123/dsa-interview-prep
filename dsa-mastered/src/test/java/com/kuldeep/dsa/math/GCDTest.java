package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GCDTest {

    @Test
    void gcdBasics() {
        assertEquals(6, GCD.gcd(48, 18));
        assertEquals(6, GCD.gcd(18, 48));
        assertEquals(1, GCD.gcd(17, 5));
        assertEquals(6, GCD.gcdRecursive(48, 18));
    }

    @Test
    void zerosAndNegatives() {
        assertEquals(5, GCD.gcd(0, 5));
        assertEquals(5, GCD.gcd(5, 0));
        assertEquals(0, GCD.gcd(0, 0));
        assertEquals(6, GCD.gcd(-48, 18));
        assertEquals(6, GCD.gcd(-48, -18));
    }

    @Test
    void intMinValueDoesNotOverflow() {
        assertEquals(2147483648L, GCD.gcd(Integer.MIN_VALUE, 0));
        assertEquals(2, GCD.gcd(Integer.MIN_VALUE, 6));
    }

    @Test
    void lcm() {
        assertEquals(12, GCD.lcm(4, 6));
        assertEquals(0, GCD.lcm(0, 6));
        assertEquals(12, GCD.lcm(-4, 6));
        // Would overflow int: 2147483647 * 2147483646
        assertEquals(2147483647L * 2147483646L, GCD.lcm(Integer.MAX_VALUE, Integer.MAX_VALUE - 1));
    }

    @Test
    void allVersionsAgree() {
        for (int a = -20; a <= 20; a++) {
            for (int b = -20; b <= 20; b++) {
                long expected = GCD.gcd(a, b);
                assertEquals(expected, GCD.gcdRecursive(a, b));
                assertEquals(expected, GCD.gcdBruteForce(a, b));
            }
        }
    }
}
