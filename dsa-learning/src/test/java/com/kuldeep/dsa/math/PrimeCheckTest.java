package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PrimeCheck")
class PrimeCheckTest {

    @Test
    @DisplayName("2, 3, 29 and Integer.MAX_VALUE are prime")
    void primes() {
        assertTrue(PrimeCheck.isPrime(2));
        assertTrue(PrimeCheck.isPrime(3));
        assertTrue(PrimeCheck.isPrime(29));
        assertTrue(PrimeCheck.isPrime(Integer.MAX_VALUE)); // 2^31 - 1 is prime
    }

    @Test
    @DisplayName("1, 0, -7, 49, 25 and 65537 * 32749 are not prime")
    void nonPrimes() {
        assertFalse(PrimeCheck.isPrime(1));
        assertFalse(PrimeCheck.isPrime(0));
        assertFalse(PrimeCheck.isPrime(-7));
        assertFalse(PrimeCheck.isPrime(49));
        assertFalse(PrimeCheck.isPrime(25));
        assertFalse(PrimeCheck.isPrime(2146271213)); // 65537 * 32749
    }

    @Test
    @DisplayName("primesUpTo(20) -> [2..19]; primesUpTo(2) -> [2]; primesUpTo(1) -> []; 168 primes <= 1000")
    void sieve() {
        assertEquals(List.of(2, 3, 5, 7, 11, 13, 17, 19), PrimeCheck.primesUpTo(20));
        assertEquals(List.of(2), PrimeCheck.primesUpTo(2));
        assertTrue(PrimeCheck.primesUpTo(1).isEmpty());
        assertEquals(168, PrimeCheck.primesUpTo(1000).size());
    }

}
