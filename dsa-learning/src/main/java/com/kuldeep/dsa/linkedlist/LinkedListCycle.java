package com.kuldeep.dsa.linkedlist;

import com.kuldeep.dsa.common.ListNode;

/**
 * Linked List Cycle (LeetCode 141, Easy) and Linked List Cycle II (LeetCode 142, Medium)
 *
 * Implement two methods. Use O(1) extra memory.
 *   - hasCycle: return true if following next pointers from head ever revisits a node.
 *   - detectCycleStart: return the node where the cycle begins, or null if there is no cycle.
 *
 * Example 1:
 *   Input:  3 -> 2 -> 0 -> -4, and -4 points back to the node 2
 *   Output: hasCycle = true, detectCycleStart = the node with value 2
 * Example 2:
 *   Input:  1 -> 2, and 2 points back to 1
 *   Output: hasCycle = true, detectCycleStart = the head
 * Example 3:
 *   Input:  1 -> 2 -> 3 -> 4
 *   Output: hasCycle = false, detectCycleStart = null
 *
 * Constraints:
 *   - 0 <= number of nodes <= 10^4. A node may point to itself.
 *   - An empty list (null) has no cycle.
 */
public final class LinkedListCycle {

    private LinkedListCycle() {
    }

    /** True if the list contains a cycle. */
    public static boolean hasCycle(ListNode head) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /** First node of the cycle, or null. */
    public static ListNode detectCycleStart(ListNode head) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
