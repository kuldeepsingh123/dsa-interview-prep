package com.kuldeep.dsa.binarysearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinarySearchTest {

    private final int[] sorted = {-1, 0, 3, 5, 9, 12};

    @Test
    void findsTarget() {
        assertEquals(4, BinarySearch.search(sorted, 9));
        assertEquals(0, BinarySearch.search(sorted, -1));
        assertEquals(5, BinarySearch.search(sorted, 12));
        assertEquals(4, BinarySearch.searchRecursive(sorted, 9));
    }

    @Test
    void missingTarget() {
        assertEquals(-1, BinarySearch.search(sorted, 2));
        assertEquals(-1, BinarySearch.search(sorted, -100));
        assertEquals(-1, BinarySearch.search(sorted, 100));
        assertEquals(-1, BinarySearch.searchRecursive(sorted, 2));
    }

    @Test
    void edgeCases() {
        assertEquals(-1, BinarySearch.search(null, 1));
        assertEquals(-1, BinarySearch.search(new int[0], 1));
        assertEquals(0, BinarySearch.search(new int[] {7}, 7));
        assertEquals(-1, BinarySearch.searchRecursive(null, 1));
        assertEquals(1, BinarySearch.search(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE));
    }

    @Test
    void firstOccurrenceWithDuplicates() {
        int[] withDuplicates = {1, 2, 2, 2, 3};
        assertEquals(1, BinarySearch.firstOccurrence(withDuplicates, 2));
        assertEquals(-1, BinarySearch.firstOccurrence(withDuplicates, 4));
        assertEquals(-1, BinarySearch.firstOccurrence(null, 4));
    }
}
