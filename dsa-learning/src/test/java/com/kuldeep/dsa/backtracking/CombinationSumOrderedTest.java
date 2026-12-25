package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CombinationSumOrdered (LC 377)")
class CombinationSumOrderedTest {

    @Test
    @DisplayName("[1,2,3], target 4 -> 7 ordered sequences in lexicographic order")
    void listsOrderedSequences() {
        List<List<Integer>> expected = List.of(
                List.of(1, 1, 1, 1), List.of(1, 1, 2), List.of(1, 2, 1), List.of(1, 3),
                List.of(2, 1, 1), List.of(2, 2), List.of(3, 1));
        assertEquals(expected, CombinationSumOrdered.listSequences(new int[] {1, 2, 3}, 4));
    }

    @Test
    @DisplayName("countWays: [1,2,3] -> 4 is 7, -> 5 is 13; [9] -> 3 is 0")
    void countsOrderedSequences() {
        assertEquals(7, CombinationSumOrdered.countWays(new int[] {1, 2, 3}, 4));
        assertEquals(13, CombinationSumOrdered.countWays(new int[] {1, 2, 3}, 5));
        assertEquals(0, CombinationSumOrdered.countWays(new int[] {9}, 3)); // LC 377 example 2
    }

    @Test
    @DisplayName("countWays equals listSequences(...).size() for targets 0..15")
    void countMatchesListSize() {
        int[] candidates = {3, 1, 2, 5};
        for (int target = 0; target <= 15; target++) {
            assertEquals(CombinationSumOrdered.listSequences(candidates, target).size(),
                    CombinationSumOrdered.countWays(candidates, target));
        }
    }

    @Test
    @DisplayName("[1,2], target 60 -> 2504730781961 (needs long)")
    void largeCountUsesLong() {
        // Steps {1, 2} to reach 60 = F(61), well beyond Integer.MAX_VALUE.
        assertEquals(2504730781961L, CombinationSumOrdered.countWays(new int[] {1, 2}, 60));
    }

    @Test
    @DisplayName("[1,2]: target 91 -> 7540113804746346429; target 92 -> ArithmeticException (overflow)")
    void overflowThrowsInsteadOfWrapping() {
        // Steps {1, 2}: target 91 = F(92) fits in a long, target 92 = F(93) does not.
        assertEquals(7540113804746346429L, CombinationSumOrdered.countWays(new int[] {1, 2}, 91));
        assertThrows(ArithmeticException.class, () -> CombinationSumOrdered.countWays(new int[] {1, 2}, 92));
    }

    @Test
    @DisplayName("duplicate candidates [2,2], target 4 -> one sequence [[2,2]], count 1")
    void duplicateCandidatesDoNotDuplicateResults() {
        assertEquals(List.of(List.of(2, 2)), CombinationSumOrdered.listSequences(new int[] {2, 2}, 4));
        assertEquals(1, CombinationSumOrdered.countWays(new int[] {2, 2}, 4));
    }

    @Test
    @DisplayName("null / impossible / negative target -> [] or 0; target 0 -> [[]] and 1; candidate <= 0 -> IllegalArgumentException")
    void edgeCases() {
        assertTrue(CombinationSumOrdered.listSequences(null, 3).isEmpty());
        assertTrue(CombinationSumOrdered.listSequences(new int[] {2}, 3).isEmpty());
        assertTrue(CombinationSumOrdered.listSequences(new int[] {2}, -1).isEmpty());
        assertEquals(List.of(List.of()), CombinationSumOrdered.listSequences(new int[] {2}, 0));
        assertEquals(1, CombinationSumOrdered.countWays(new int[] {2}, 0));
        assertEquals(0, CombinationSumOrdered.countWays(null, 3));
        assertEquals(0, CombinationSumOrdered.countWays(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumOrdered.listSequences(new int[] {-1, 2}, 3));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumOrdered.countWays(new int[] {0, 2}, 3));
    }
}
