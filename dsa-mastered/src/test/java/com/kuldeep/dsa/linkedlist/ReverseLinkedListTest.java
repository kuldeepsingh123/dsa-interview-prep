package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static com.kuldeep.dsa.common.ListUtils.toArray;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ReverseLinkedListTest {

    @Test
    void reversesIteratively() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, toArray(ReverseLinkedList.reverse(fromArray(1, 2, 3, 4, 5))));
        assertArrayEquals(new int[] {2, 1}, toArray(ReverseLinkedList.reverse(fromArray(1, 2))));
    }

    @Test
    void reversesRecursively() {
        assertArrayEquals(new int[] {5, 4, 3, 2, 1},
                toArray(ReverseLinkedList.reverseRecursive(fromArray(1, 2, 3, 4, 5))));
    }

    @Test
    void edgeCases() {
        assertNull(ReverseLinkedList.reverse(null));
        assertNull(ReverseLinkedList.reverseRecursive(null));
        assertArrayEquals(new int[] {7}, toArray(ReverseLinkedList.reverse(fromArray(7))));
        assertArrayEquals(new int[] {7}, toArray(ReverseLinkedList.reverseRecursive(fromArray(7))));
        assertArrayEquals(new int[] {1, 1, -2}, toArray(ReverseLinkedList.reverse(fromArray(-2, 1, 1))));
    }
}
