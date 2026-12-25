package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static com.kuldeep.dsa.common.ListUtils.toArray;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("RemoveNthNodeFromEnd (LC 19)")
class RemoveNthNodeFromEndTest {

    @Test
    @DisplayName("1->2->3->4->5, n = 2 -> 1->2->3->5")
    void removesFromMiddle() {
        assertArrayEquals(new int[] {1, 2, 3, 5},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3, 4, 5), 2)));
    }

    @Test
    @DisplayName("n = length removes the head; n = 1 removes the tail")
    void removesHeadAndTail() {
        assertArrayEquals(new int[] {2, 3},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3), 3)));
        assertArrayEquals(new int[] {1, 2},
                toArray(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2, 3), 1)));
    }

    @Test
    @DisplayName("single node, n = 1 -> null")
    void singleNodeBecomesEmpty() {
        assertNull(RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1), 1));
    }

    @Test
    @DisplayName("n > length, n = 0, or empty list -> IllegalArgumentException")
    void invalidNThrows() {
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2), 3));
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(fromArray(1, 2), 0));
        assertThrows(IllegalArgumentException.class, () -> RemoveNthNodeFromEnd.removeNthFromEnd(null, 1));
    }

}
