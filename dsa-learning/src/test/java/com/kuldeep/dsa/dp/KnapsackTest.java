package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classic: 0/1 Knapsack (Medium)")
class KnapsackTest {

    @Test
    @DisplayName("weights [1,3,4,5], values [1,4,5,7], capacity 7 -> 9")
    void example1() {
        assertEquals(9, Knapsack.maxValue(new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 7));
        assertEquals(9, Knapsack.maxValue2D(new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 7));
    }

    @Test
    @DisplayName("weights [10,20,30], values [60,100,120], capacity 50 -> 220")
    void example2() {
        assertEquals(220, Knapsack.maxValue(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
        assertEquals(220, Knapsack.maxValue2D(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    }

    @Test
    @DisplayName("one item (weight 1, value 10), capacity 3 -> 10, not 30")
    void eachItemUsedAtMostOnce() {
        assertEquals(10, Knapsack.maxValue(new int[] {1}, new int[] {10}, 3));
        assertEquals(10, Knapsack.maxValue2D(new int[] {1}, new int[] {10}, 3));
    }

    @Test
    @DisplayName("nothing fits, capacity 0, or no items -> 0")
    void nothingFits() {
        assertEquals(0, Knapsack.maxValue(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue(new int[] {1}, new int[] {10}, 0));
        assertEquals(0, Knapsack.maxValue(new int[0], new int[0], 10));
        assertEquals(0, Knapsack.maxValue2D(new int[] {5, 6}, new int[] {10, 20}, 4));
        assertEquals(0, Knapsack.maxValue2D(new int[0], new int[0], 10));
    }

    @Test
    @DisplayName("maxValue2D == maxValue for capacities 0..20")
    void tableMatchesOneDimension() {
        int[] weights = {2, 3, 4, 5, 9};
        int[] values = {3, 4, 5, 8, 10};
        for (int capacity = 0; capacity <= 20; capacity++) {
            assertEquals(Knapsack.maxValue(weights, values, capacity), Knapsack.maxValue2D(weights, values, capacity));
        }
    }
}
