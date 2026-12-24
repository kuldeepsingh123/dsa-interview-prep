package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;

/**
 * Problem: Remove the n-th node from the end of a linked list and return its head.
 *          (LeetCode 19)
 * Example: 1->2->3->4->5, n = 2 -> 1->2->3->5
 * Pattern: Two pointers (fixed gap) with a dummy head
 * Approach:
 *  - A dummy node before head makes removing the head itself a normal case.
 *  - Move 'fast' n + 1 steps ahead of 'slow' (both start at dummy).
 *  - Move both together until fast is null; slow now sits just before the target.
 *  - Unlink: slow.next = slow.next.next. One pass.
 * Time: O(L) | Space: O(1)
 */
public final class RemoveNthNodeFromEnd {

    private RemoveNthNodeFromEnd() {
    }

    /** Optimal: one pass with a gap of n between two pointers. */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive: " + n);
        }
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int step = 0; step <= n; step++) {
            if (fast == null) {
                throw new IllegalArgumentException("n is larger than the list length: " + n);
            }
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    /** Two-pass version: count the length, then walk to node (length - n). */
    public static ListNode removeNthFromEndTwoPass(ListNode head, int n) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        if (n <= 0 || n > length) {
            throw new IllegalArgumentException("n must be between 1 and " + length + ": " + n);
        }
        ListNode dummy = new ListNode(0, head);
        ListNode beforeTarget = dummy;
        for (int i = 0; i < length - n; i++) {
            beforeTarget = beforeTarget.next;
        }
        beforeTarget.next = beforeTarget.next.next;
        return dummy.next;
    }
}
