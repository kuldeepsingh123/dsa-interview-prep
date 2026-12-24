package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ArmstrongNumberTest {

    @Test
    void armstrongNumbers() {
        assertTrue(ArmstrongNumber.isArmstrong(153));
        assertTrue(ArmstrongNumber.isArmstrong(370));
        assertTrue(ArmstrongNumber.isArmstrong(9474));
        assertTrue(ArmstrongNumber.isArmstrong(0));
        assertTrue(ArmstrongNumber.isArmstrong(7));
    }

    @Test
    void notArmstrong() {
        assertFalse(ArmstrongNumber.isArmstrong(123));
        assertFalse(ArmstrongNumber.isArmstrong(10));
        assertFalse(ArmstrongNumber.isArmstrong(-153));
        assertFalse(ArmstrongNumber.isArmstrong(Integer.MAX_VALUE));
    }

    @Test
    void range() {
        assertEquals(List.of(153, 370, 371, 407), ArmstrongNumber.armstrongNumbersInRange(100, 999));
        assertEquals(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9), ArmstrongNumber.armstrongNumbersInRange(-5, 10));
        assertTrue(ArmstrongNumber.armstrongNumbersInRange(10, 5).isEmpty());
    }
}
