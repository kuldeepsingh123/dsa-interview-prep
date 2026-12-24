package com.kuldeep.dsa.twopointers;

/**
 * Problem: nums1 has length m + n (first m are real values, last n are empty slots);
 *          nums2 has n values. Both are sorted. Merge nums2 into nums1 in place. (LeetCode 88)
 * Example: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3 -> [1,2,2,3,5,6]
 * Pattern: Two pointers (from the back)
 * Approach:
 *  - Fill nums1 from the end, so we never overwrite a value we still need.
 *  - Pointers i (end of real nums1), j (end of nums2), write (last slot).
 *  - Place the larger of nums1[i] and nums2[j] at write, move that pointer back.
 *  - When nums2 is exhausted we're done; leftovers of nums1 are already in place.
 * Time: O(m + n) | Space: O(1)
 */
public final class MergeSortedArrays {

    private MergeSortedArrays() {
    }

    /** In-place merge into nums1 (LeetCode 88). */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int write = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[write] = nums1[i];
                i--;
            } else {
                nums1[write] = nums2[j];
                j--;
            }
            write--;
        }
    }

    /** Merge two sorted arrays into a new array (front-to-back two pointers). */
    public static int[] mergeIntoNew(int[] first, int[] second) {
        int[] a = first == null ? new int[0] : first;
        int[] b = second == null ? new int[0] : second;
        int[] merged = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int write = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                merged[write++] = a[i++];
            } else {
                merged[write++] = b[j++];
            }
        }
        while (i < a.length) {
            merged[write++] = a[i++];
        }
        while (j < b.length) {
            merged[write++] = b[j++];
        }
        return merged;
    }
}
