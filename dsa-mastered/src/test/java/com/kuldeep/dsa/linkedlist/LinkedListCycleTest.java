package com.kuldeep.dsa.linkedlist;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.kuldeep.dsa.common.ListNode;
import com.kuldeep.dsa.common.ListUtils;
import org.junit.jupiter.api.Test;

class LinkedListCycleTest {

    /** Builds a list and links the tail back to the node at cycleIndex (-1 = no cycle). */
    private static ListNode listWithCycle(int cycleIndex, int... values) {
        ListNode head = ListUtils.fromArray(values);
        if (cycleIndex >= 0) {
            ListUtils.tail(head).next = ListUtils.nodeAt(head, cycleIndex);
        }
        return head;
    }

    @Test
    void detectsCycle() {
        ListNode head = listWithCycle(1, 3, 2, 0, -4);
        assertTrue(LinkedListCycle.hasCycle(head));
        assertTrue(LinkedListCycle.hasCycleWithSet(head));
        assertSame(ListUtils.nodeAt(head, 1), LinkedListCycle.detectCycleStart(head));
    }

    @Test
    void cycleBackToHeadAndSelfLoop() {
        ListNode twoNodes = listWithCycle(0, 1, 2);
        assertTrue(LinkedListCycle.hasCycle(twoNodes));
        assertSame(twoNodes, LinkedListCycle.detectCycleStart(twoNodes));

        ListNode selfLoop = listWithCycle(0, 1);
        assertTrue(LinkedListCycle.hasCycle(selfLoop));
        assertSame(selfLoop, LinkedListCycle.detectCycleStart(selfLoop));
    }

    @Test
    void noCycle() {
        ListNode head = listWithCycle(-1, 1, 2, 3, 4);
        assertFalse(LinkedListCycle.hasCycle(head));
        assertFalse(LinkedListCycle.hasCycleWithSet(head));
        assertNull(LinkedListCycle.detectCycleStart(head));
    }

    @Test
    void edgeCases() {
        assertFalse(LinkedListCycle.hasCycle(null));
        assertFalse(LinkedListCycle.hasCycle(new ListNode(1)));
        assertNull(LinkedListCycle.detectCycleStart(null));
        assertFalse(LinkedListCycle.hasCycleWithSet(null));
    }
}
