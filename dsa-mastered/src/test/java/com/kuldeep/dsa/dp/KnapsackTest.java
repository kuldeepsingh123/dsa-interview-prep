package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KnapsackTest {

    @Test
    void example1() {
        assertEquals(9, Knapsack.maxValue(new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 7));
        assertEquals(9, Knapsack.maxValue2D(new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 7));
    }

    @Test
    void example2() {
        assertEquals(220, Knapsack.maxValue(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
        assertEquals(220, Knapsack.maxValue2D(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    }

    @Test
    void eachItemUsedAtMostOnce() {
        assertEquals(10, Knapsack.maxValue(new int[] {1}, new int[] {10}, 3));
        assertEquals(10, Knapsack.maxValue2D(new int[] {1}, new int[] {10}, 3));
    }

    @Test
    void nothingFits() {
        assertEquals(0, Knapsack.maxValue(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue(new int[] {1}, new int[] {10}, 0));
        assertEquals(0, Knapsack.maxValue(new int[0], new int[0], 10));
        assertEquals(0, Knapsack.maxValue2D(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue2D(new int[0], new int[0], 10));
    }

    @Test
    void tableMatchesOneDimension() {
        int[] weights = {2, 3, 4, 5, 9};
        int[] values = {3, 4, 5, 8, 10};
        for (int capacity = 0; capacity <= 20; capacity++) {
            assertEquals(Knapsack.maxValue(weights, values, capacity), Knapsack.maxValue2D(weights, values, capacity));
        }
    }
}
