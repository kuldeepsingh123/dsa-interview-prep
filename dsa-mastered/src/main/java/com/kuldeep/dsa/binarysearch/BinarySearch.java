package com.kuldeep.dsa.binarysearch;

/**
 * Problem: Given a sorted array and a target, return the index of target or -1. (LeetCode 704)
 * Example: [-1, 0, 3, 5, 9, 12], target 9 -> 4 ; target 2 -> -1
 * Pattern: Binary search
 * Approach:
 *  - Keep a search range [low, high]; look at the middle element.
 *  - Equal -> found. Middle too small -> search right half. Too big -> left half.
 *  - mid = low + (high - low) / 2 avoids int overflow of (low + high).
 *  - Variants: first occurrence (for duplicates) keeps searching left after a match.
 * Time: O(log n) | Space: O(1) iterative, O(log n) recursive
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    /** Iterative binary search. Returns any index of target, or -1. */
    public static int search(int[] sorted, int target) {
        if (sorted == null) {
            return -1;
        }
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /** Recursive binary search. */
    public static int searchRecursive(int[] sorted, int target) {
        if (sorted == null) {
            return -1;
        }
        return searchRecursive(sorted, target, 0, sorted.length - 1);
    }

    private static int searchRecursive(int[] sorted, int target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (sorted[mid] == target) {
            return mid;
        } else if (sorted[mid] < target) {
            return searchRecursive(sorted, target, mid + 1, high);
        } else {
            return searchRecursive(sorted, target, low, mid - 1);
        }
    }

    /** Index of the first occurrence of target when duplicates exist, or -1. */
    public static int firstOccurrence(int[] sorted, int target) {
        if (sorted == null) {
            return -1;
        }
        int low = 0;
        int high = sorted.length - 1;
        int answer = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                answer = mid;
                high = mid - 1; // keep looking left
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }
}
