package com.kuldeep.dsa.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Helpers to build, read and print linked lists in tests.
 */
public final class ListUtils {

    private ListUtils() {
    }

    /** Builds a list from values; returns null for null or empty input. */
    public static ListNode fromArray(int... values) {
        if (values == null || values.length == 0) {
            return null;
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** Copies list values into an array. Stops safely if the list has a cycle. */
    public static int[] toArray(ListNode head) {
        List<Integer> values = new ArrayList<>();
        Set<ListNode> visited = new HashSet<>();
        ListNode current = head;
        while (current != null && visited.add(current)) {
            values.add(current.val);
            current = current.next;
        }
        int[] result = new int[values.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = values.get(i);
        }
        return result;
    }

    /** Formats a list as "1 -> 2 -> 3"; an empty list prints as "null". */
    public static String toString(ListNode head) {
        if (head == null) {
            return "null";
        }
        int[] values = toArray(head);
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                builder.append(" -> ");
            }
            builder.append(values[i]);
        }
        return builder.toString();
    }

    /** Returns the node at the given 0-based index, or null if out of range. */
    public static ListNode nodeAt(ListNode head, int index) {
        ListNode current = head;
        for (int i = 0; i < index && current != null; i++) {
            current = current.next;
        }
        return current;
    }

    /** Returns the last node of the list, or null for an empty list. */
    public static ListNode tail(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }
}
