package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("AddBinaryString (LC 67)")
class AddBinaryStringTest {

    @Test
    @DisplayName("\"11\" + \"1\" -> \"100\"; \"1010\" + \"1011\" -> \"10101\"")
    void addsBinaryStrings() {
        assertEquals("100", AddBinaryString.addBinary("11", "1"));
        assertEquals("10101", AddBinaryString.addBinary("1010", "1011"));
    }

    @Test
    @DisplayName("zeros and leading zeros: \"0\"+\"0\" -> \"0\", \"00\"+\"0\" -> \"0\", \"0011\"+\"10\" -> \"101\"")
    void zerosAndLeadingZeros() {
        assertEquals("0", AddBinaryString.addBinary("0", "0"));
        assertEquals("0", AddBinaryString.addBinary("00", "0"));
        assertEquals("1", AddBinaryString.addBinary("0", "1"));
        assertEquals("101", AddBinaryString.addBinary("0011", "10"));
    }

    @Test
    @DisplayName("100 ones + \"1\" -> 1 followed by 100 zeros (longer than a long)")
    void longerThanLong() {
        String a = "1".repeat(100);
        String expected = "1" + "0".repeat(100);
        assertEquals(expected, AddBinaryString.addBinary(a, "1"));
    }

    @Test
    @DisplayName("null, empty or non-binary input -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> AddBinaryString.addBinary(null, "1"));
        assertThrows(IllegalArgumentException.class, () -> AddBinaryString.addBinary("", "1"));
        assertThrows(IllegalArgumentException.class, () -> AddBinaryString.addBinary("12", "1"));
    }
}
