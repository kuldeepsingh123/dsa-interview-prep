package com.kuldeep.dsa.common;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ListUtils (support code, already implemented)")
class ListUtilsTest {

    @Test
    @DisplayName("fromArray(1,2,3) builds 1 -> 2 -> 3 and reads back the same values")
    void buildsAndReadsList() {
        ListNode head = ListUtils.fromArray(1, 2, 3);
        assertArrayEquals(new int[] {1, 2, 3}, ListUtils.toArray(head));
        assertEquals("1 -> 2 -> 3", ListUtils.toString(head));
    }

    @Test
    @DisplayName("empty / null input gives a null list, an empty array and \"null\"")
    void emptyAndNullInputGiveNullList() {
        assertNull(ListUtils.fromArray());
        assertNull(ListUtils.fromArray((int[]) null));
        assertArrayEquals(new int[0], ListUtils.toArray(null));
        assertEquals("null", ListUtils.toString(null));
    }

    @Test
    @DisplayName("nodeAt returns the node at an index (null when out of range); tail returns the last node")
    void nodeAtAndTail() {
        ListNode head = ListUtils.fromArray(5, 6, 7);
        assertEquals(6, ListUtils.nodeAt(head, 1).val);
        assertNull(ListUtils.nodeAt(head, 5));
        assertSame(ListUtils.nodeAt(head, 2), ListUtils.tail(head));
        assertNull(ListUtils.tail(null));
    }

    @Test
    @DisplayName("toArray stops instead of looping forever on a cyclic list")
    void toArrayStopsOnCycle() {
        ListNode head = ListUtils.fromArray(1, 2, 3);
        ListUtils.tail(head).next = head;
        assertArrayEquals(new int[] {1, 2, 3}, ListUtils.toArray(head));
    }
}
