package com.kuldeep.dsa.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("56. Merge Intervals (Medium)")
class MergeIntervalsTest {

    @Test
    @DisplayName("[[1,3],[2,6],[8,10],[15,18]] -> [[1,6],[8,10],[15,18]]")
    void example1() {
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}},
                MergeIntervals.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
    }

    @Test
    @DisplayName("[[1,4],[4,5]] -> [[1,5]] (touching intervals merge)")
    void example2Touching() {
        assertArrayEquals(new int[][] {{1, 5}}, MergeIntervals.merge(new int[][] {{1, 4}, {4, 5}}));
    }

    @Test
    @DisplayName("[[4,7],[1,4]] -> [[1,7]] (unsorted input)")
    void example3Unsorted() {
        assertArrayEquals(new int[][] {{1, 7}}, MergeIntervals.merge(new int[][] {{4, 7}, {1, 4}}));
    }

    @Test
    @DisplayName("[[5,5]] -> [[5,5]]")
    void singleInterval() {
        assertArrayEquals(new int[][] {{5, 5}}, MergeIntervals.merge(new int[][] {{5, 5}}));
    }

    @Test
    @DisplayName("[[1,10],[2,3],[4,5]] -> [[1,10]] (contained intervals)")
    void containedIntervals() {
        assertArrayEquals(new int[][] {{1, 10}}, MergeIntervals.merge(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
    }

    @Test
    @DisplayName("[[3,4],[1,2]] -> [[1,2],[3,4]] (no overlap, output sorted)")
    void noOverlap() {
        assertArrayEquals(new int[][] {{1, 2}, {3, 4}}, MergeIntervals.merge(new int[][] {{3, 4}, {1, 2}}));
    }

    @Test
    @DisplayName("[[1,4],[0,0]] -> [[0,0],[1,4]]")
    void pointInterval() {
        assertArrayEquals(new int[][] {{0, 0}, {1, 4}}, MergeIntervals.merge(new int[][] {{1, 4}, {0, 0}}));
    }

    @Test
    @DisplayName("[[1,2],[2,3],[3,4]] -> [[1,4]] (chain of touching intervals)")
    void chain() {
        assertArrayEquals(new int[][] {{1, 4}}, MergeIntervals.merge(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
    }
}
