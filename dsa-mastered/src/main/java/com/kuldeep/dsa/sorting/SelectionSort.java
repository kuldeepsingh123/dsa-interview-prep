package com.kuldeep.dsa.sorting;

/**
 * Problem: Sort an integer array in ascending order using selection sort.
 * Example: [64, 25, 12, 22, 11] -> [11, 12, 22, 25, 64]
 * Pattern: Sorting (select the minimum)
 * Approach:
 *  - For each position i, find the smallest element in nums[i..n-1].
 *  - Swap it into position i; the prefix nums[0..i] is now sorted and final.
 *  - Makes at most n - 1 swaps (useful when writes are expensive).
 *  - Not stable, in place.
 * Time: O(n^2) in all cases | Space: O(1)
 */
public final class SelectionSort {

    private SelectionSort() {
    }

    public static void sort(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = nums[i];
                nums[i] = nums[minIndex];
                nums[minIndex] = temp;
            }
        }
    }
}
