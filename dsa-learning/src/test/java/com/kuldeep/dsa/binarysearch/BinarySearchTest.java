package com.kuldeep.dsa.binarysearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("BinarySearch (LC 704)")
class BinarySearchTest {

    private final int[] sorted = {-1, 0, 3, 5, 9, 12};

    @Test
    @DisplayName("finds targets in the middle, first and last positions")
    void findsTarget() {
        assertEquals(4, BinarySearch.search(sorted, 9));
        assertEquals(0, BinarySearch.search(sorted, -1));
        assertEquals(5, BinarySearch.search(sorted, 12));
    }

    @Test
    @DisplayName("absent target (inside, below, above the range) -> -1")
    void missingTarget() {
        assertEquals(-1, BinarySearch.search(sorted, 2));
        assertEquals(-1, BinarySearch.search(sorted, -100));
        assertEquals(-1, BinarySearch.search(sorted, 100));
    }

    @Test
    @DisplayName("null / [] -> -1; single element; works with MIN_VALUE and MAX_VALUE")
    void edgeCases() {
        assertEquals(-1, BinarySearch.search(null, 1));
        assertEquals(-1, BinarySearch.search(new int[0], 1));
        assertEquals(0, BinarySearch.search(new int[] {7}, 7));
        assertEquals(1, BinarySearch.search(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("firstOccurrence([1,2,2,2,3], 2) -> 1; absent or null -> -1")
    void firstOccurrenceWithDuplicates() {
        int[] withDuplicates = {1, 2, 2, 2, 3};
        assertEquals(1, BinarySearch.firstOccurrence(withDuplicates, 2));
        assertEquals(-1, BinarySearch.firstOccurrence(withDuplicates, 4));
        assertEquals(-1, BinarySearch.firstOccurrence(null, 4));
    }
}
