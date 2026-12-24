package com.kuldeep.dsa.backtracking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class PermutationTest {

    @Test
    void permutesDistinctNumbers() {
        List<List<Integer>> expected = List.of(
                List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1));
        assertEquals(expected, Permutation.permute(new int[] {1, 2, 3}));
    }

    @Test
    void countIsNFactorialAndAllUnique() {
        List<List<Integer>> result = Permutation.permute(new int[] {1, 2, 3, 4, 5});
        assertEquals(120, result.size());
        assertEquals(120, new HashSet<>(result).size());
    }

    @Test
    void uniquePermutationsWithDuplicates() {
        List<List<Integer>> expected = List.of(List.of(1, 1, 2), List.of(1, 2, 1), List.of(2, 1, 1));
        assertEquals(expected, Permutation.permuteUnique(new int[] {1, 2, 1}));
        assertEquals(1, Permutation.permuteUnique(new int[] {7, 7, 7}).size());
        assertEquals(6, Permutation.permute(new int[] {1, 1, 2}).size()); // plain version repeats
    }

    @Test
    void stringPermutations() {
        assertEquals(List.of("abc", "acb", "bac", "bca", "cab", "cba"), Permutation.permutations("abc"));
        assertEquals(List.of("aab", "aba", "baa"), Permutation.permutations("aba"));
        assertEquals(List.of(""), Permutation.permutations(""));
    }

    @Test
    void edgeCases() {
        assertTrue(Permutation.permute(null).isEmpty());
        assertTrue(Permutation.permute(new int[0]).isEmpty());
        assertEquals(List.of(List.of(-1)), Permutation.permute(new int[] {-1}));
        assertTrue(Permutation.permuteUnique(null).isEmpty());
        assertTrue(Permutation.permutations(null).isEmpty());
    }
}
