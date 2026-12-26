package com.kuldeep.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class DailyTemperaturesTest {

    @Test
    void example1() {
        assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0},
                DailyTemperatures.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
    }

    @Test
    void example2() {
        assertArrayEquals(new int[] {1, 1, 1, 0}, DailyTemperatures.dailyTemperatures(new int[] {30, 40, 50, 60}));
    }

    @Test
    void example3() {
        assertArrayEquals(new int[] {1, 1, 0}, DailyTemperatures.dailyTemperatures(new int[] {30, 60, 90}));
    }

    @Test
    void singleDay() {
        assertArrayEquals(new int[] {0}, DailyTemperatures.dailyTemperatures(new int[] {70}));
    }

    @Test
    void decreasing() {
        assertArrayEquals(new int[] {0, 0, 0, 0}, DailyTemperatures.dailyTemperatures(new int[] {90, 80, 70, 60}));
    }

    @Test
    void equalIsNotWarmer() {
        assertArrayEquals(new int[] {0, 0, 0}, DailyTemperatures.dailyTemperatures(new int[] {50, 50, 50}));
    }

    @Test
    void oneWarmDayResolvesMany() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1, 0},
                DailyTemperatures.dailyTemperatures(new int[] {55, 54, 53, 52, 51, 60}));
    }
}
