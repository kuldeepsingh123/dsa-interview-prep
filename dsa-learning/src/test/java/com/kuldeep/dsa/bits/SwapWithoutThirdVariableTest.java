package com.kuldeep.dsa.bits;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("SwapWithoutThirdVariable")
class SwapWithoutThirdVariableTest {

    @Test
    @DisplayName("swapXor([5,10], 0, 1) -> [10,5]")
    void xorSwap() {
        int[] nums = {5, 10};
        SwapWithoutThirdVariable.swapXor(nums, 0, 1);
        assertArrayEquals(new int[] {10, 5}, nums);
    }

    @Test
    @DisplayName("swapArithmetic([-7,3,99], 0, 2) -> [99,3,-7]")
    void arithmeticSwap() {
        int[] nums = {-7, 3, 99};
        SwapWithoutThirdVariable.swapArithmetic(nums, 0, 2);
        assertArrayEquals(new int[] {99, 3, -7}, nums);
    }

    @Test
    @DisplayName("both swaps work for MAX_VALUE / MIN_VALUE (overflow must not corrupt values)")
    void arithmeticSwapSurvivesOverflow() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE - 5};
        SwapWithoutThirdVariable.swapArithmetic(nums, 0, 1);
        assertArrayEquals(new int[] {Integer.MAX_VALUE - 5, Integer.MAX_VALUE}, nums);

        int[] extremes = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        SwapWithoutThirdVariable.swapXor(extremes, 0, 1);
        assertArrayEquals(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}, extremes);
    }

    @Test
    @DisplayName("i == j keeps the value (XOR with itself must not zero it)")
    void sameIndexKeepsValue() {
        int[] nums = {8};
        SwapWithoutThirdVariable.swapXor(nums, 0, 0);
        assertArrayEquals(new int[] {8}, nums);
        SwapWithoutThirdVariable.swapArithmetic(nums, 0, 0);
        assertArrayEquals(new int[] {8}, nums);
    }

    @Test
    @DisplayName("swapping two equal values keeps them")
    void equalValues() {
        int[] nums = {4, 4};
        SwapWithoutThirdVariable.swapXor(nums, 0, 1);
        assertArrayEquals(new int[] {4, 4}, nums);
    }

    @Test
    @DisplayName("null -> IllegalArgumentException; bad index -> IndexOutOfBoundsException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> SwapWithoutThirdVariable.swapXor(null, 0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> SwapWithoutThirdVariable.swapXor(new int[] {1}, 0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> SwapWithoutThirdVariable.swapArithmetic(new int[] {1}, -1, 0));
    }
}
