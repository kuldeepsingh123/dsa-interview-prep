package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class FindDuplicatesTest {

    @Test
    void findsDuplicatesInOrder() {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        assertEquals(List.of(2, 3), FindDuplicates.findDuplicates(nums));
    }

    @Test
    void reportsEachDuplicateOnce() {
        assertEquals(List.of(5), FindDuplicates.findDuplicates(new int[] {5, 5, 5, 5}));
    }

    @Test
    void handlesNegativesAndZero() {
        assertEquals(List.of(-1, 0), FindDuplicates.findDuplicates(new int[] {-1, 0, -1, 0, 9}));
    }

    @Test
    void edgeCasesReturnEmpty() {
        assertTrue(FindDuplicates.findDuplicates(null).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[0]).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[] {1}).isEmpty());
        assertTrue(FindDuplicates.findDuplicates(new int[] {1, 2, 3}).isEmpty());
    }

    @Test
    void bruteForceMatchesOptimal() {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1, 3};
        // Same values; brute force lists them by FIRST occurrence, optimal by SECOND occurrence.
        assertEquals(new HashSet<>(FindDuplicates.findDuplicates(nums)),
                new HashSet<>(FindDuplicates.findDuplicatesBruteForce(nums)));
        assertEquals(List.of(3, 2), FindDuplicates.findDuplicatesBruteForce(nums));
        assertTrue(FindDuplicates.findDuplicatesBruteForce(null).isEmpty());
    }
}
