package com.kuldeep.dsa.sorting;

/**
 * Problem: Sort an integer array in ascending order using bubble sort.
 * Example: [5, 1, 4, 2, 8] -> [1, 2, 4, 5, 8]
 * Pattern: Sorting (adjacent swaps)
 * Approach:
 *  - Repeatedly walk the array, swapping adjacent elements that are out of order.
 *  - After pass k, the k largest elements have "bubbled" to the end, so each pass
 *    can stop one position earlier.
 *  - Early exit: if a pass makes no swap, the array is already sorted.
 *  - Stable and in place.
 * Time: O(n^2) worst/average, O(n) best (already sorted) | Space: O(1)
 */
public final class BubbleSort {

    private BubbleSort() {
    }

    public static void sort(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        int n = nums.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < n - 1 - pass; i++) {
                if (nums[i] > nums[i + 1]) {
                    int temp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }
}
