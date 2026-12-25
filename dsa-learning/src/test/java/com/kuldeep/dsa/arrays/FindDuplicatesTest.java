package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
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

}
