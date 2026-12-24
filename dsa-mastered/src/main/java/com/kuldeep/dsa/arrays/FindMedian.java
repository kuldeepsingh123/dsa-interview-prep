package com.kuldeep.dsa.arrays;

import java.util.Arrays;

/**
 * Problem: Find the median of an unsorted integer array. For an odd length it is the
 *          middle value after sorting; for an even length, the average of the two middle values.
 * Example: [5, 1, 9, 3, 7] -> 5.0 ; [5, 1, 9, 3, 7, 2] -> 4.0
 * Pattern: Selection (Quickselect) / Sorting
 * Approach:
 *  - Work on a copy so the caller's array is not modified.
 *  - Quickselect finds the k-th smallest element in O(n) average by partitioning
 *    around a pivot and recursing into only one side.
 *  - Odd length: select index n/2. Even length: select n/2 - 1 and n/2 and average them
 *    using long arithmetic (two large ints can overflow when added).
 *  - The sorting version is simpler and a perfectly good first answer: O(n log n).
 * Time: O(n) average, O(n^2) worst | Space: O(n) for the copy
 */
public final class FindMedian {

    private FindMedian() {
    }

    /** Optimal (average case): Quickselect. */
    public static double findMedian(int[] nums) {
        validate(nums);
        int[] copy = Arrays.copyOf(nums, nums.length);
        int n = copy.length;
        if (n % 2 == 1) {
            return quickSelect(copy, n / 2);
        }
        long lower = quickSelect(copy, n / 2 - 1);
        long upper = quickSelect(copy, n / 2);
        return (lower + upper) / 2.0;
    }

    /** Simple version: sort a copy, then read the middle. O(n log n). */
    public static double findMedianBySorting(int[] nums) {
        validate(nums);
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        int n = sorted.length;
        if (n % 2 == 1) {
            return sorted[n / 2];
        }
        long sum = (long) sorted[n / 2 - 1] + sorted[n / 2];
        return sum / 2.0;
    }

    /** Returns the k-th smallest element (0-based), rearranging the array in place. */
    private static int quickSelect(int[] nums, int k) {
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int pivotIndex = partition(nums, low, high);
            if (pivotIndex == k) {
                return nums[k];
            } else if (pivotIndex < k) {
                low = pivotIndex + 1;
            } else {
                high = pivotIndex - 1;
            }
        }
        return nums[low];
    }

    /** Lomuto partition using the middle element as pivot (avoids worst case on sorted input). */
    private static int partition(int[] nums, int low, int high) {
        int middle = low + (high - low) / 2;
        swap(nums, middle, high);
        int pivot = nums[high];
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (nums[i] < pivot) {
                swap(nums, i, storeIndex);
                storeIndex++;
            }
        }
        swap(nums, storeIndex, high);
        return storeIndex;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void validate(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Median is undefined for a null or empty array");
        }
    }
}
