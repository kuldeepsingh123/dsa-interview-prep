package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimeCheckTest {

    @Test
    void primes() {
        assertTrue(PrimeCheck.isPrime(2));
        assertTrue(PrimeCheck.isPrime(3));
        assertTrue(PrimeCheck.isPrime(29));
        assertTrue(PrimeCheck.isPrime(Integer.MAX_VALUE)); // 2^31 - 1 is prime
    }

    @Test
    void nonPrimes() {
        assertFalse(PrimeCheck.isPrime(1));
        assertFalse(PrimeCheck.isPrime(0));
        assertFalse(PrimeCheck.isPrime(-7));
        assertFalse(PrimeCheck.isPrime(49));
        assertFalse(PrimeCheck.isPrime(25));
        assertFalse(PrimeCheck.isPrime(2146271213)); // 65537 * 32749
    }

    @Test
    void sieve() {
        assertEquals(List.of(2, 3, 5, 7, 11, 13, 17, 19), PrimeCheck.primesUpTo(20));
        assertEquals(List.of(2), PrimeCheck.primesUpTo(2));
        assertTrue(PrimeCheck.primesUpTo(1).isEmpty());
        assertEquals(168, PrimeCheck.primesUpTo(1000).size());
    }

    @Test
    void allVersionsAgree() {
        List<Integer> sievePrimes = PrimeCheck.primesUpTo(2000);
        for (int n = -5; n <= 2000; n++) {
            boolean expected = PrimeCheck.isPrimeBruteForce(n);
            assertEquals(expected, PrimeCheck.isPrime(n));
            assertEquals(expected, sievePrimes.contains(n));
        }
    }
}
