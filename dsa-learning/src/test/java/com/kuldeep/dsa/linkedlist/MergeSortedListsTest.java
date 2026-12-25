package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static com.kuldeep.dsa.common.ListUtils.toArray;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MergeSortedLists (LC 21)")
class MergeSortedListsTest {

    @Test
    @DisplayName("1->2->4 + 1->3->4 -> 1->1->2->3->4->4")
    void mergesTwoLists() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4},
                toArray(MergeSortedLists.merge(fromArray(1, 2, 4), fromArray(1, 3, 4))));
    }

    @Test
    @DisplayName("negatives and lists of different lengths merge in order")
    void differentLengthsAndNegatives() {
        assertArrayEquals(new int[] {-5, -1, 0, 2, 8, 9},
                toArray(MergeSortedLists.merge(fromArray(-1, 8, 9), fromArray(-5, 0, 2))));
        assertArrayEquals(new int[] {1, 2, 3, 4},
                toArray(MergeSortedLists.merge(fromArray(4), fromArray(1, 2, 3))));
    }

    @Test
    @DisplayName("null + null -> null; null + [0] -> [0]; [0] + null -> [0]")
    void emptyLists() {
        assertNull(MergeSortedLists.merge(null, null));
        assertArrayEquals(new int[] {0}, toArray(MergeSortedLists.merge(null, fromArray(0))));
        assertArrayEquals(new int[] {0}, toArray(MergeSortedLists.merge(fromArray(0), null)));
    }

}
