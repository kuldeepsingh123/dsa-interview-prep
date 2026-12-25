package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CombinationSum (LC 39)")
class CombinationSumTest {

    @Test
    @DisplayName("[2,3,6,7], target 7 -> [[2,2,3], [7]]")
    void classicExample() {
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)),
                CombinationSum.combinationSum(new int[] {2, 3, 6, 7}, 7));
    }

    @Test
    @DisplayName("[2,3,5], target 8 -> [[2,2,2,2], [2,3,3], [3,5]]")
    void multipleCombinations() {
        assertEquals(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)),
                CombinationSum.combinationSum(new int[] {2, 3, 5}, 8));
    }

    @Test
    @DisplayName("unsorted with duplicates [7,3,2,2,6], target 7 -> [[2,2,3], [7]] (no repeated combinations)")
    void unsortedAndDuplicateCandidates() {
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)),
                CombinationSum.combinationSum(new int[] {7, 3, 2, 2, 6}, 7));
    }

    @Test
    @DisplayName("no solution [2], target 1 -> []; target 0 -> [[]]")
    void noSolutionAndZeroTarget() {
        assertTrue(CombinationSum.combinationSum(new int[] {2}, 1).isEmpty());
        assertEquals(List.of(List.of()), CombinationSum.combinationSum(new int[] {1, 2}, 0));
    }

    @Test
    @DisplayName("null / [] / negative target -> []; a candidate <= 0 -> IllegalArgumentException")
    void edgeCases() {
        assertTrue(CombinationSum.combinationSum(null, 5).isEmpty());
        assertTrue(CombinationSum.combinationSum(new int[0], 5).isEmpty());
        assertTrue(CombinationSum.combinationSum(new int[] {1}, -1).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.combinationSum(new int[] {0, 1}, 3));
    }

}
