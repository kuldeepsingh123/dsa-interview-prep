package com.kuldeep.dsa.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class ProductExceptSelfTest {

    @Test
    void basicCase() {
        assertArrayEquals(new int[] {24, 12, 8, 6}, ProductExceptSelf.productExceptSelf(new int[] {1, 2, 3, 4}));
    }

    @Test
    void withOneZero() {
        assertArrayEquals(new int[] {0, 0, 9, 0, 0},
                ProductExceptSelf.productExceptSelf(new int[] {-1, 1, 0, -3, 3}));
    }

    @Test
    void withTwoZeros() {
        assertArrayEquals(new int[] {0, 0, 0}, ProductExceptSelf.productExceptSelf(new int[] {0, 4, 0}));
    }

    @Test
    void negativesAndPair() {
        assertArrayEquals(new int[] {-6, 6, -4}, ProductExceptSelf.productExceptSelf(new int[] {2, -2, 3}));
        assertArrayEquals(new int[] {5, 3}, ProductExceptSelf.productExceptSelf(new int[] {3, 5}));
    }

    @Test
    void edgeCases() {
        assertArrayEquals(new int[0], ProductExceptSelf.productExceptSelf(null));
        assertArrayEquals(new int[0], ProductExceptSelf.productExceptSelf(new int[0]));
        assertArrayEquals(new int[] {1}, ProductExceptSelf.productExceptSelf(new int[] {7}));
    }

    @Test
    void bruteForceMatchesOptimal() {
        int[] nums = {2, 3, -1, 4, 5};
        assertArrayEquals(ProductExceptSelf.productExceptSelf(nums), ProductExceptSelf.productExceptSelfBruteForce(nums));
    }
}
