package com.kuldeep.dsa.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class MergeIntervalsTest {

    @Test
    void example1() {
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}},
                MergeIntervals.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
    }

    @Test
    void example2Touching() {
        assertArrayEquals(new int[][] {{1, 5}}, MergeIntervals.merge(new int[][] {{1, 4}, {4, 5}}));
    }

    @Test
    void example3Unsorted() {
        assertArrayEquals(new int[][] {{1, 7}}, MergeIntervals.merge(new int[][] {{4, 7}, {1, 4}}));
    }

    @Test
    void singleInterval() {
        assertArrayEquals(new int[][] {{5, 5}}, MergeIntervals.merge(new int[][] {{5, 5}}));
    }

    @Test
    void containedIntervals() {
        assertArrayEquals(new int[][] {{1, 10}}, MergeIntervals.merge(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
    }

    @Test
    void noOverlap() {
        assertArrayEquals(new int[][] {{1, 2}, {3, 4}}, MergeIntervals.merge(new int[][] {{3, 4}, {1, 2}}));
    }

    @Test
    void pointInterval() {
        assertArrayEquals(new int[][] {{0, 0}, {1, 4}}, MergeIntervals.merge(new int[][] {{1, 4}, {0, 0}}));
    }

    @Test
    void chain() {
        assertArrayEquals(new int[][] {{1, 4}}, MergeIntervals.merge(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
    }
}
