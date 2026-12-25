package com.kuldeep.dsa.linkedlist;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.kuldeep.dsa.common.ListNode;
import com.kuldeep.dsa.common.ListUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("LinkedListCycle (LC 141 / LC 142)")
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
    @DisplayName("3 -> 2 -> 0 -> -4 -> (back to 2): hasCycle true, cycle starts at node 2")
    void detectsCycle() {
        ListNode head = listWithCycle(1, 3, 2, 0, -4);
        assertTrue(LinkedListCycle.hasCycle(head));
        assertSame(ListUtils.nodeAt(head, 1), LinkedListCycle.detectCycleStart(head));
    }

    @Test
    @DisplayName("cycle back to the head, and a node pointing to itself: start = head")
    void cycleBackToHeadAndSelfLoop() {
        ListNode twoNodes = listWithCycle(0, 1, 2);
        assertTrue(LinkedListCycle.hasCycle(twoNodes));
        assertSame(twoNodes, LinkedListCycle.detectCycleStart(twoNodes));

        ListNode selfLoop = listWithCycle(0, 1);
        assertTrue(LinkedListCycle.hasCycle(selfLoop));
        assertSame(selfLoop, LinkedListCycle.detectCycleStart(selfLoop));
    }

    @Test
    @DisplayName("1 -> 2 -> 3 -> 4: hasCycle false, detectCycleStart null")
    void noCycle() {
        ListNode head = listWithCycle(-1, 1, 2, 3, 4);
        assertFalse(LinkedListCycle.hasCycle(head));
        assertNull(LinkedListCycle.detectCycleStart(head));
    }

    @Test
    @DisplayName("null and a single node without a loop: no cycle")
    void edgeCases() {
        assertFalse(LinkedListCycle.hasCycle(null));
        assertFalse(LinkedListCycle.hasCycle(new ListNode(1)));
        assertNull(LinkedListCycle.detectCycleStart(null));
    }
}
