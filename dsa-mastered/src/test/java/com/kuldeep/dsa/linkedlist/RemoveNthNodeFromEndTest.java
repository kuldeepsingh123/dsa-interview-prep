package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static com.kuldeep.dsa.common.ListUtils.toArray;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class RemoveNthNodeFromEndTest {

    @Test
    void removesFromMiddle() {
        assertArrayEquals(new int[] {1, 2, 3, 5},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3, 4, 5), 2)));
    }

    @Test
    void removesHeadAndTail() {
        assertArrayEquals(new int[] {2, 3},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3), 3)));
        assertArrayEquals(new int[] {1, 2},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3), 1)));
    }

    @Test
    void singleNodeBecomesEmpty() {
        assertNull(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1), 1));
        assertNull(RemoveNthNodeFromEnd.removeNthFromEndTwoPass(fromArray(1), 1));
    }

    @Test
    void invalidNThrows() {
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2), 3));
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2), 0));
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(null, 1));
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEndTwoPass(fromArray(1), 2));
    }

    @Test
    void twoPassMatches() {
        assertArrayEquals(new int[] {1, 2, 3, 5},
                toArray(RemoveNthNodeFromEnd.removeNthFromEndTwoPass(fromArray(1, 2, 3, 4, 5), 2)));
    }
}
