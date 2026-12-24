package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;

/**
 * Problem: Reverse a singly linked list and return the new head. (LeetCode 206)
 * Example: 1->2->3->4->5 -> 5->4->3->2->1
 * Pattern: Linked list pointer manipulation
 * Approach:
 *  - Keep three references: previous, current, next.
 *  - Save current.next, point current.next back to previous.
 *  - Step previous and current forward by one.
 *  - When current is null, previous is the new head.
 * Time: O(n) | Space: O(1) iterative, O(n) recursive
 */
public final class ReverseLinkedList {

    private ReverseLinkedList() {
    }

    /** Optimal: iterative three-pointer reversal. */
    public static ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    /** Recursive: reverse the rest, then hook the current node onto its end. */
    public static ListNode reverseRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}
