package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationSumTest {

    @Test
    void classicExample() {
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)),
                CombinationSum.combinationSum(new int[] {2, 3, 6, 7}, 7));
    }

    @Test
    void multipleCombinations() {
        assertEquals(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)),
                CombinationSum.combinationSum(new int[] {2, 3, 5}, 8));
    }

    @Test
    void unsortedAndDuplicateCandidates() {
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)),
                CombinationSum.combinationSum(new int[] {7, 3, 2, 2, 6}, 7));
    }

    @Test
    void noSolutionAndZeroTarget() {
        assertTrue(CombinationSum.combinationSum(new int[] {2}, 1).isEmpty());
        assertEquals(List.of(List.of()), CombinationSum.combinationSum(new int[] {1, 2}, 0));
    }

    @Test
    void edgeCases() {
        assertTrue(CombinationSum.combinationSum(null, 5).isEmpty());
        assertTrue(CombinationSum.combinationSum(new int[0], 5).isEmpty());
        assertTrue(CombinationSum.combinationSum(new int[] {1}, -1).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.combinationSum(new int[] {0, 1}, 3));
    }

    @Test
    void pickOrSkipGivesSameSet() {
        int[] candidates = {2, 3, 5};
        assertEquals(new HashSet<>(CombinationSum.combinationSum(candidates, 8)),
                new HashSet<>(CombinationSum.combinationSumPickOrSkip(candidates, 8)));
        assertEquals(4, CombinationSum.combinationSumPickOrSkip(new int[] {1, 2, 3}, 4).size());
    }
}
