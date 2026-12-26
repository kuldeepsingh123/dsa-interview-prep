package com.kuldeep.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("739. Daily Temperatures (Medium)")
class DailyTemperaturesTest {

    @Test
    @DisplayName("[73,74,75,71,69,72,76,73] -> [1,1,4,2,1,1,0,0]")
    void example1() {
        assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0},
                DailyTemperatures.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
    }

    @Test
    @DisplayName("[30,40,50,60] -> [1,1,1,0]")
    void example2() {
        assertArrayEquals(new int[] {1, 1, 1, 0}, DailyTemperatures.dailyTemperatures(new int[] {30, 40, 50, 60}));
    }

    @Test
    @DisplayName("[30,60,90] -> [1,1,0]")
    void example3() {
        assertArrayEquals(new int[] {1, 1, 0}, DailyTemperatures.dailyTemperatures(new int[] {30, 60, 90}));
    }

    @Test
    @DisplayName("[70] -> [0]")
    void singleDay() {
        assertArrayEquals(new int[] {0}, DailyTemperatures.dailyTemperatures(new int[] {70}));
    }

    @Test
    @DisplayName("strictly decreasing -> all 0")
    void decreasing() {
        assertArrayEquals(new int[] {0, 0, 0, 0}, DailyTemperatures.dailyTemperatures(new int[] {90, 80, 70, 60}));
    }

    @Test
    @DisplayName("equal temperatures are not warmer -> all 0")
    void equalIsNotWarmer() {
        assertArrayEquals(new int[] {0, 0, 0}, DailyTemperatures.dailyTemperatures(new int[] {50, 50, 50}));
    }

    @Test
    @DisplayName("[55,54,53,52,51,60] -> [5,4,3,2,1,0]")
    void oneWarmDayResolvesMany() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1, 0},
                DailyTemperatures.dailyTemperatures(new int[] {55, 54, 53, 52, 51, 60}));
    }
}
