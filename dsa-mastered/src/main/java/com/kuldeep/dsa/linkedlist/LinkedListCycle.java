package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;
import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Determine whether a linked list has a cycle (LeetCode 141), and if so
 *          find the node where the cycle begins (LeetCode 142).
 * Example: 3->2->0->-4 with -4 pointing back to 2 -> true, cycle starts at node 2
 * Pattern: Fast and slow pointers (Floyd's tortoise and hare)
 * Approach:
 *  - slow moves 1 step, fast moves 2 steps. If there is a cycle they must meet.
 *  - If fast reaches null, the list ends, so there is no cycle.
 *  - Cycle start: after meeting, reset one pointer to head; move both 1 step at a time.
 *    They meet again exactly at the cycle entry.
 * Time: O(n) | Space: O(1)
 */
public final class LinkedListCycle {

    private LinkedListCycle() {
    }

    /** Optimal: Floyd's algorithm. */
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    /** Returns the first node of the cycle, or null if there is no cycle. */
    public static ListNode detectCycleStart(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }

    /** Brute force: remember visited nodes. O(n) time, O(n) space. */
    public static boolean hasCycleWithSet(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode current = head;
        while (current != null) {
            if (!visited.add(current)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
