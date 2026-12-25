package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("MiddleOfLinkedList (LC 876)")
class MiddleOfLinkedListTest {

    @Test
    @DisplayName("1->2->3->4->5 -> node 3")
    void oddLength() {
        assertEquals(3, MiddleOfLinkedList.middleNode(fromArray(1, 2, 3, 4, 5)).val);
    }

    @Test
    @DisplayName("even length returns the SECOND middle: 1..6 -> 4, 1->2 -> 2")
    void evenLengthReturnsSecondMiddle() {
        assertEquals(4, MiddleOfLinkedList.middleNode(fromArray(1, 2, 3, 4, 5, 6)).val);
        assertEquals(2, MiddleOfLinkedList.middleNode(fromArray(1, 2)).val);
    }

    @Test
    @DisplayName("null -> null; single node -> that node")
    void edgeCases() {
        assertNull(MiddleOfLinkedList.middleNode(null));
        assertEquals(9, MiddleOfLinkedList.middleNode(fromArray(9)).val);
    }

}
