package com.kuldeep.dsa.twopointers;

/**
 * Problem: Reverse an integer array in place.
 * Example: [1, 2, 3, 4, 5] -> [5, 4, 3, 2, 1]
 * Pattern: Two pointers (converging)
 * Approach:
 *  - Start one pointer at each end.
 *  - Swap the two elements, then move both pointers inward.
 *  - Stop when the pointers meet; the middle element (odd length) stays put.
 * Time: O(n) | Space: O(1)
 */
public final class ReverseArray {

    private ReverseArray() {
    }

    /** Reverses the array in place. Null and empty arrays are left as they are. */
    public static void reverse(int[] nums) {
        if (nums == null) {
            return;
        }
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    /** Non-mutating version: returns a reversed copy. O(n) extra space. */
    public static int[] reversedCopy(int[] nums) {
        if (nums == null) {
            return new int[0];
        }
        int[] reversed = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            reversed[i] = nums[nums.length - 1 - i];
        }
        return reversed;
    }
}
