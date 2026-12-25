package com.kuldeep.dsa.common;

/**
 * Singly linked list node, shared by every linked-list problem.
 * Fields are public on purpose: this mirrors the LeetCode definition so
 * solutions read the same way they would on a whiteboard.
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    @Override
    public String toString() {
        return "ListNode(" + val + ")";
    }
}
