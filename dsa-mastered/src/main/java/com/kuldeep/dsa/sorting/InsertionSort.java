package com.kuldeep.dsa.sorting;

/**
 * Problem: Sort an integer array in ascending order using insertion sort.
 * Example: [12, 11, 13, 5, 6] -> [5, 6, 11, 12, 13]
 * Pattern: Sorting (build a sorted prefix)
 * Approach:
 *  - Treat nums[0..i-1] as already sorted.
 *  - Take key = nums[i]; shift every larger element of the prefix one step right.
 *  - Drop key into the gap. Repeat for every i.
 *  - Stable, in place, and very fast on nearly-sorted data.
 * Time: O(n^2) worst/average, O(n) best (already sorted) | Space: O(1)
 */
public final class InsertionSort {

    private InsertionSort() {
    }

    public static void sort(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        for (int i = 1; i < nums.length; i++) {
            int key = nums[i];
            int j = i - 1;
            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;
        }
    }
}
