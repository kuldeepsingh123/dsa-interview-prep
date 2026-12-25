package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ProductExceptSelf (LC 238)")
class ProductExceptSelfTest {

    @Test
    @DisplayName("[1,2,3,4] -> [24,12,8,6]")
    void basicCase() {
        assertArrayEquals(new int[] {24, 12, 8, 6}, ProductExceptSelf.productExceptSelf(new int[] {1, 2, 3, 4}));
    }

    @Test
    @DisplayName("one zero: [-1,1,0,-3,3] -> [0,0,9,0,0]")
    void withOneZero() {
        assertArrayEquals(new int[] {0, 0, 9, 0, 0},
                ProductExceptSelf.productExceptSelf(new int[] {-1, 1, 0, -3, 3}));
    }

    @Test
    @DisplayName("two zeros: [0,4,0] -> [0,0,0]")
    void withTwoZeros() {
        assertArrayEquals(new int[] {0, 0, 0}, ProductExceptSelf.productExceptSelf(new int[] {0, 4, 0}));
    }

    @Test
    @DisplayName("negatives [2,-2,3] -> [-6,6,-4]; pair [3,5] -> [5,3]")
    void negativesAndPair() {
        assertArrayEquals(new int[] {-6, 6, -4}, ProductExceptSelf.productExceptSelf(new int[] {2, -2, 3}));
        assertArrayEquals(new int[] {5, 3}, ProductExceptSelf.productExceptSelf(new int[] {3, 5}));
    }

    @Test
    @DisplayName("null and [] -> []; single element [7] -> [1]")
    void edgeCases() {
        assertArrayEquals(new int[0], ProductExceptSelf.productExceptSelf(null));
        assertArrayEquals(new int[0], ProductExceptSelf.productExceptSelf(new int[0]));
        assertArrayEquals(new int[] {1}, ProductExceptSelf.productExceptSelf(new int[] {7}));
    }

}
