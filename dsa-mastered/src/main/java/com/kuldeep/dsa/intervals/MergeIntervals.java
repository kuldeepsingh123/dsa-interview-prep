package com.kuldeep.dsa.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 56. Merge Intervals (Medium): https://leetcode.com/problems/merge-intervals/
 *
 * Given an array of intervals where intervals[i] = [start, end], merge all overlapping intervals
 * and return an array of the non-overlapping intervals that cover all the input intervals.
 *
 * Example 1: Input: intervals = [[1,3],[2,6],[8,10],[15,18]]  Output: [[1,6],[8,10],[15,18]]
 * Example 2: Input: intervals = [[1,4],[4,5]]  Output: [[1,5]]  Explanation: touching intervals merge
 * Example 3: Input: intervals = [[4,7],[1,4]]  Output: [[1,7]]
 *
 * Constraints: 1 <= intervals.length <= 10^4; intervals[i].length == 2; 0 <= start <= end <= 10^4
 *
 * Approach: Sort by start, then sweep. If the next interval starts at or before the end of the
 * last merged one, extend that end (take the max: the next one may sit inside it); otherwise
 * start a new merged interval.
 * Time: O(n log n)  Space: O(n) for the output (plus the sort)
 */
public final class MergeIntervals {

    private MergeIntervals() {
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval); // gap before this one: start a new merged interval
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }
}
