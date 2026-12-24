package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;

/**
 * Problem: Return the middle node of a linked list. With two middles (even length),
 *          return the second one. (LeetCode 876)
 * Example: 1->2->3->4->5 -> 3 ; 1->2->3->4->5->6 -> 4
 * Pattern: Fast and slow pointers
 * Approach:
 *  - slow moves 1 step, fast moves 2 steps.
 *  - When fast reaches the end, slow has covered half the distance: the middle.
 *  - Loop condition (fast != null && fast.next != null) gives the second middle.
 * Time: O(n) | Space: O(1)
 */
public final class MiddleOfLinkedList {

    private MiddleOfLinkedList() {
    }

    /** Optimal: one pass with fast and slow pointers. */
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    /** Two-pass version: count nodes, then walk length / 2 steps. */
    public static ListNode middleNodeTwoPass(ListNode head) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        ListNode current = head;
        for (int i = 0; i < length / 2; i++) {
            current = current.next;
        }
        return current;
    }
}
