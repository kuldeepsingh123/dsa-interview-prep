package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Factorial")
class FactorialTest {

    @Test
    @DisplayName("0! = 1, 1! = 1, 5! = 120")
    void smallValues() {
        assertEquals(1, Factorial.factorial(0));
        assertEquals(1, Factorial.factorial(1));
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    @DisplayName("20! = 2432902008176640000")
    void largestThatFitsInLong() {
        assertEquals(2432902008176640000L, Factorial.factorial(20));
    }

    @Test
    @DisplayName("21! as long -> ArithmeticException")
    void overflowIsRejected() {
        assertThrows(ArithmeticException.class, () -> Factorial.factorial(21));
    }

    @Test
    @DisplayName("factorialBig(21) = 51090942171709440000; factorialBig(0) = 1")
    void bigIntegerVersion() {
        assertEquals(new BigInteger("51090942171709440000"), Factorial.factorialBig(21));
        assertEquals(BigInteger.ONE, Factorial.factorialBig(0));
        assertEquals(BigInteger.valueOf(Factorial.factorial(15)), Factorial.factorialBig(15));
    }

    @Test
    @DisplayName("negative n -> IllegalArgumentException")
    void negativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialBig(-1));
    }
}
