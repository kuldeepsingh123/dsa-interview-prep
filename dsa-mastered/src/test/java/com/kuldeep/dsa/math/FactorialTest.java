package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;

class FactorialTest {

    @Test
    void smallValues() {
        assertEquals(1, Factorial.factorial(0));
        assertEquals(1, Factorial.factorial(1));
        assertEquals(120, Factorial.factorial(5));
        assertEquals(120, Factorial.factorialRecursive(5));
    }

    @Test
    void largestThatFitsInLong() {
        assertEquals(2432902008176640000L, Factorial.factorial(20));
        assertEquals(2432902008176640000L, Factorial.factorialRecursive(20));
    }

    @Test
    void overflowIsRejected() {
        assertThrows(ArithmeticException.class, () -> Factorial.factorial(21));
        assertThrows(ArithmeticException.class, () -> Factorial.factorialRecursive(21));
    }

    @Test
    void bigIntegerVersion() {
        assertEquals(new BigInteger("51090942171709440000"), Factorial.factorialBig(21));
        assertEquals(BigInteger.ONE, Factorial.factorialBig(0));
        assertEquals(BigInteger.valueOf(Factorial.factorial(15)), Factorial.factorialBig(15));
    }

    @Test
    void negativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialRecursive(-1));
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialBig(-1));
    }
}
