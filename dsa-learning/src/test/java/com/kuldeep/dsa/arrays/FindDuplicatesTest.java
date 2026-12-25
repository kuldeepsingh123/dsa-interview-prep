package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("FindDuplicates")
class FindDuplicatesTest {

    @Test
    @DisplayName("[4,3,2,7,8,2,3,1] -> [2, 3] (order of second occurrence)")
    void findsDuplicatesInOrder() {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        assertEquals(List.of(2, 3), FindDuplicates.findDuplicates(nums));
    }

    @Test
    @DisplayName("[5,5,5,5] -> [5] (each duplicate reported once)")
    void reportsEachDuplicateOnce() {
        assertEquals(List.of(5), FindDuplicates.findDuplicates(new int[] {5, 5, 5, 5}));
    }

    @Test
    @DisplayName("[-1,0,-1,0,9] -> [-1, 0] (negatives and zero)")
    void handlesNegativesAndZero() {
        assertEquals(List.of(-1, 0), FindDuplicates.findDuplicates(new int[] {-1, 0, -1, 0, 9}));
    }

    @Test
    @DisplayName("null, [], [1] and [1,2,3] -> empty list")
    void edgeCasesReturnEmpty() {
        assertTrue(FindDuplicates.findDuplicates(null).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[0]).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[] {1}).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[] {1, 2, 3}).isEmpty());
    }

    @Nested
    @DisplayName("BruteForce")
    class BruteForce {

        @Test
        @DisplayName("null -> empty list")
        void nullReturnsEmpty() {
            assertTrue(FindDuplicates.findDuplicatesBruteForce(null).isEmpty());
        }

        @Test
        @DisplayName("[] -> empty list")
        void emptyReturnsEmpty() {
            assertTrue(FindDuplicates.findDuplicatesBruteForce(new int[0]).isEmpty());
        }

        @Test
        @DisplayName("[7] -> empty list (single element)")
        void singleElementReturnsEmpty() {
            assertTrue(FindDuplicates.findDuplicatesBruteForce(new int[] {7}).isEmpty());
        }

        @Test
        @DisplayName("[1,2,3] -> [] (no duplicates)")
        void noDuplicates() {
            assertEquals(List.of(), FindDuplicates.findDuplicatesBruteForce(new int[] {1, 2, 3}));
        }

        @Test
        @DisplayName("[1,2,3,2] -> [2] (one duplicate)")
        void oneDuplicate() {
            assertEquals(List.of(2), FindDuplicates.findDuplicatesBruteForce(new int[] {1, 2, 3, 2}));
        }

        @Test
        @DisplayName("[5,5,5] -> [5] (value repeated 3+ times reported once)")
        void repeatedValueReportedOnce() {
            assertEquals(List.of(5), FindDuplicates.findDuplicatesBruteForce(new int[] {5, 5, 5}));
        }

        @Test
        @DisplayName("[2,1,1,2] -> [2, 1] (order of first occurrence)")
        void firstOccurrenceOrder() {
            assertEquals(List.of(2, 1), FindDuplicates.findDuplicatesBruteForce(new int[] {2, 1, 1, 2}));
        }

        @Test
        @DisplayName("[-1,0,-1,0] -> [-1, 0] (negatives and zero)")
        void negativesAndZero() {
            assertEquals(List.of(-1, 0), FindDuplicates.findDuplicatesBruteForce(new int[] {-1, 0, -1, 0}));
        }

        @Test
        @DisplayName("[3,1,4,1,5,9,2,6,5,3,5] -> same set of duplicates as findDuplicates")
        void sameSetAsOptimal() {
            int[] nums = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
            assertEquals(new HashSet<>(FindDuplicates.findDuplicates(nums)),
                    new HashSet<>(FindDuplicates.findDuplicatesBruteForce(nums)));
        }
    }
}
