package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Knapsack (0/1)")
class KnapsackTest {

    @Test
    @DisplayName("weights [1,3,4,5], values [1,4,5,7], capacity 7 -> 9")
    void classicExample() {
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        assertEquals(9, Knapsack.maxValue(weights, values, 7));
    }

    @Test
    @DisplayName("one item (w 1, v 10), capacity 3 -> 10 (not 30: each item at most once)")
    void eachItemUsedOnlyOnce() {
        // Unbounded would give 3 * 10 = 30; 0/1 allows the item once.
        assertEquals(10, Knapsack.maxValue(new int[] {1}, new int[] {10}, 3));
    }

    @Test
    @DisplayName("weights [10,20,30], values [60,100,120], capacity 50 -> 220")
    void textbookExample() {
        assertEquals(220, Knapsack.maxValue(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    }

    @Test
    @DisplayName("nothing fits / capacity 0 / no items -> 0")
    void nothingFits() {
        assertEquals(0, Knapsack.maxValue(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue(new int[] {1}, new int[] {10}, 0));
        assertEquals(0, Knapsack.maxValue(new int[0], new int[0], 10));
    }

    @Test
    @DisplayName("null, length mismatch, negative capacity, weight <= 0 -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(null, new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {1}, new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {1}, new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {0}, new int[] {1}, 1));
    }

}
