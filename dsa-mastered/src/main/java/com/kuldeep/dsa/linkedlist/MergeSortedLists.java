package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;

/**
 * Problem: Merge two sorted linked lists into one sorted list by splicing their nodes.
 *          (LeetCode 21)
 * Example: 1->2->4 and 1->3->4 -> 1->1->2->3->4->4
 * Pattern: Linked list / two pointers with a dummy head
 * Approach:
 *  - A dummy node removes the special case of choosing the head.
 *  - Compare the heads of both lists; attach the smaller one to tail and advance it.
 *  - When one list runs out, attach the rest of the other list in one step.
 *  - No new nodes are created; existing nodes are relinked.
 * Time: O(m + n) | Space: O(1) iterative, O(m + n) recursive (call stack)
 */
public final class MergeSortedLists {

    private MergeSortedLists() {
    }

    /** Optimal: iterative merge with a dummy head. */
    public static ListNode merge(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (first != null && second != null) {
            if (first.val <= second.val) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = (first != null) ? first : second;
        return dummy.next;
    }

    /** Recursive merge: elegant, but uses O(m + n) stack. */
    public static ListNode mergeRecursive(ListNode first, ListNode second) {
        if (first == null) {
            return second;
        }
        if (second == null) {
            return first;
        }
        if (first.val <= second.val) {
            first.next = mergeRecursive(first.next, second);
            return first;
        }
        second.next = mergeRecursive(first, second.next);
        return second;
    }
}
