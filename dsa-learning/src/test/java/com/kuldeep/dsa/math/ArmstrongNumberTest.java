package com.kuldeep.dsa.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ArmstrongNumber (LC 1134)")
class ArmstrongNumberTest {

    @Test
    @DisplayName("153, 370, 9474, 0 and 7 are Armstrong numbers")
    void armstrongNumbers() {
        assertTrue(ArmstrongNumber.isArmstrong(153));
        assertTrue(ArmstrongNumber.isArmstrong(370));
        assertTrue(ArmstrongNumber.isArmstrong(9474));
        assertTrue(ArmstrongNumber.isArmstrong(0));
        assertTrue(ArmstrongNumber.isArmstrong(7));
    }

    @Test
    @DisplayName("123, 10, -153 and Integer.MAX_VALUE are not")
    void notArmstrong() {
        assertFalse(ArmstrongNumber.isArmstrong(123));
        assertFalse(ArmstrongNumber.isArmstrong(10));
        assertFalse(ArmstrongNumber.isArmstrong(-153));
        assertFalse(ArmstrongNumber.isArmstrong(Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("100..999 -> [153,370,371,407]; -5..10 -> 0..9; from > to -> []")
    void range() {
        assertEquals(List.of(153, 370, 371, 407), ArmstrongNumber.armstrongNumbersInRange(100, 999));
        assertEquals(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9), ArmstrongNumber.armstrongNumbersInRange(-5, 10));
        assertTrue(ArmstrongNumber.armstrongNumbersInRange(10, 5).isEmpty());
    }
}
