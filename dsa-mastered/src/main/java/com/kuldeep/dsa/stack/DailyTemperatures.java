package com.kuldeep.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 739. Daily Temperatures (Medium): https://leetcode.com/problems/daily-temperatures/
 *
 * Given an array of daily temperatures, return an array answer such that answer[i] is the number
 * of days you have to wait after day i to get a warmer temperature, or 0 if there is none.
 *
 * Example 1: Input: temperatures = [73,74,75,71,69,72,76,73]  Output: [1,1,4,2,1,1,0,0]
 * Example 2: Input: temperatures = [30,40,50,60]  Output: [1,1,1,0]
 * Example 3: Input: temperatures = [30,60,90]  Output: [1,1,0]
 *
 * Constraints: 1 <= temperatures.length <= 10^5; 30 <= temperatures[i] <= 100
 *
 * Approach: Monotonic stack of indices still waiting for a warmer day (their temperatures
 * decrease from bottom to top). For each day, pop every colder day and record the wait, then
 * push today. Each index is pushed and popped at most once.
 * Time: O(n)  Space: O(n)
 */
public final class DailyTemperatures {

    private DailyTemperatures() {
    }

    public static int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length]; // days never resolved stay 0
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int today = 0; today < temperatures.length; today++) {
            while (!waiting.isEmpty() && temperatures[today] > temperatures[waiting.peek()]) {
                int colderDay = waiting.pop();
                answer[colderDay] = today - colderDay;
            }
            waiting.push(today);
        }
        return answer;
    }
}
