package com.kuldeep.dsa.common;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class ListUtilsTest {

    @Test
    void buildsAndReadsList() {
        ListNode head = ListUtils.fromArray(1, 2, 3);
        assertArrayEquals(new int[] {1, 2, 3}, ListUtils.toArray(head));
        assertEquals("1 -> 2 -> 3", ListUtils.toString(head));
    }

    @Test
    void emptyAndNullInputGiveNullList() {
        assertNull(ListUtils.fromArray());
        assertNull(ListUtils.fromArray((int[]) null));
        assertArrayEquals(new int[0], ListUtils.toArray(null));
        assertEquals("null", ListUtils.toString(null));
    }

    @Test
    void nodeAtAndTail() {
        ListNode head = ListUtils.fromArray(5, 6, 7);
        assertEquals(6, ListUtils.nodeAt(head, 1).val);
        assertNull(ListUtils.nodeAt(head, 5));
        assertSame(ListUtils.nodeAt(head, 2), ListUtils.tail(head));
        assertNull(ListUtils.tail(null));
    }

    @Test
    void toArrayStopsOnCycle() {
        ListNode head = ListUtils.fromArray(1, 2, 3);
        ListUtils.tail(head).next = head;
        assertArrayEquals(new int[] {1, 2, 3}, ListUtils.toArray(head));
    }
}
