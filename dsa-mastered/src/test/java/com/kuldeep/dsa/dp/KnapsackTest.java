package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class KnapsackTest {

    @Test
    void classicExample() {
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        assertEquals(9, Knapsack.maxValue(weights, values, 7));
        assertEquals(9, Knapsack.maxValue2D(weights, values, 7));
        assertEquals(9, Knapsack.maxValueRecursive(weights, values, 7));
    }

    @Test
    void eachItemUsedOnlyOnce() {
        // Unbounded would give 3 * 10 = 30; 0/1 allows the item once.
        assertEquals(10, Knapsack.maxValue(new int[] {1}, new int[] {10}, 3));
    }

    @Test
    void textbookExample() {
        assertEquals(220, Knapsack.maxValue(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    }

    @Test
    void nothingFits() {
        assertEquals(0, Knapsack.maxValue(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue(new int[] {1}, new int[] {10}, 0));
        assertEquals(0, Knapsack.maxValue(new int[0], new int[0], 10));
    }

    @Test
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(null, new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {1}, new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {1}, new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> Knapsack.maxValue(new int[] {0}, new int[] {1}, 1));
    }

    @Test
    void allVersionsAgree() {
        int[] weights = {2, 3, 4, 5, 9};
        int[] values = {3, 4, 5, 8, 10};
        for (int capacity = 0; capacity <= 20; capacity++) {
            int expected = Knapsack.maxValueRecursive(weights, values, capacity);
            assertEquals(expected, Knapsack.maxValue(weights, values, capacity));
            assertEquals(expected, Knapsack.maxValue2D(weights, values, capacity));
        }
    }
}
