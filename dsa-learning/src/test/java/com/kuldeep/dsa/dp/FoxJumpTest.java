package com.kuldeep.dsa.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("FoxJump")
class FoxJumpTest {

    private static final int[] ONE_TWO_THREE = {1, 2, 3};

    @Test
    @DisplayName("crossLog(3) -> 7 (distance 4); crossLog(2) -> 4 (distance 3)")
    void crossLogCoversLengthPlusOne() {
        assertEquals(7, FoxJump.crossLog(3));                 // distance 4, default jumps 1/2/3
        assertEquals(7, FoxJump.crossLog(3, ONE_TWO_THREE));
        assertEquals(FoxJump.countWays(4, ONE_TWO_THREE), FoxJump.crossLog(3));
        assertEquals(4, FoxJump.crossLog(2));                 // distance 3
    }

    @Test
    @DisplayName("countWays(3, [1,2,3]) -> 4 (exact distance); countWays(0, ...) -> 1")
    void coreCountUsesExactDistance() {
        assertEquals(4, FoxJump.countWays(3, ONE_TWO_THREE)); // NOT the log length: exact distance
        assertEquals(1, FoxJump.countWays(0, ONE_TWO_THREE)); // already there: the empty sequence
    }

    @Test
    @DisplayName("listJumpSequences(4, [1,2,3]) and crossLogSequences(3, ...) -> the 7 sequences in order")
    void listsJumpSequences() {
        List<List<Integer>> expected = List.of(
                List.of(1, 1, 1, 1), List.of(1, 1, 2), List.of(1, 2, 1), List.of(1, 3),
                List.of(2, 1, 1), List.of(2, 2), List.of(3, 1));
        assertEquals(expected, FoxJump.listJumpSequences(4, ONE_TWO_THREE));
        assertEquals(expected, FoxJump.crossLogSequences(3, ONE_TWO_THREE));
    }

    @Test
    @DisplayName("log length 0 (distance 1): jumps [1,2] -> 1 way [[1]]; jumps [2] -> 0")
    void zeroLengthLogNeedsOneJumpOfSizeOne() {
        assertEquals(1, FoxJump.crossLog(0, new int[] {1, 2}));
        assertEquals(0, FoxJump.crossLog(0, new int[] {2}));
        assertEquals(List.of(List.of(1)), FoxJump.crossLogSequences(0, new int[] {1, 2}));
    }

    @Test
    @DisplayName("log length 79, jumps [1,2] -> 37889062373143906 (needs long)")
    void largeLogUsesLong() {
        assertEquals(37889062373143906L, FoxJump.crossLog(79, new int[] {1, 2}));
    }

    @Test
    @DisplayName("negative length / distance, null / empty jumps, jump <= 0 -> IllegalArgumentException")
    void invalidInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> FoxJump.crossLog(-1));
        assertThrows(IllegalArgumentException.class, () -> FoxJump.crossLogSequences(-1, ONE_TWO_THREE));
        assertThrows(IllegalArgumentException.class, () -> FoxJump.countWays(-1, ONE_TWO_THREE));
        assertThrows(IllegalArgumentException.class, () -> FoxJump.countWays(3, null));
        assertThrows(IllegalArgumentException.class, () -> FoxJump.countWays(3, new int[0]));
        assertThrows(IllegalArgumentException.class, () -> FoxJump.listJumpSequences(3, new int[] {0}));
    }

    @Test
    @DisplayName("countWays equals listJumpSequences(...).size() for distances 0..13, jumps [1,3,4]")
    void dpMatchesBacktracking() {
        int[] jumps = {1, 3, 4};
        for (int distance = 0; distance <= 13; distance++) {
            assertEquals(FoxJump.listJumpSequences(distance, jumps).size(), FoxJump.countWays(distance, jumps));
        }
    }
}
