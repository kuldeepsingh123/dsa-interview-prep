package com.kuldeep.dsa.linkedlist;

import static com.kuldeep.dsa.common.ListUtils.fromArray;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class MiddleOfLinkedListTest {

    @Test
    void oddLength() {
        assertEquals(3, MiddleOfLinkedList.middleNode(fromArray(1, 2, 3, 4, 5)).val);
    }

    @Test
    void evenLengthReturnsSecondMiddle() {
        assertEquals(4, MiddleOfLinkedList.middleNode(fromArray(1, 2, 3, 4, 5, 6)).val);
        assertEquals(2, MiddleOfLinkedList.middleNode(fromArray(1, 2)).val);
    }

    @Test
    void edgeCases() {
        assertNull(MiddleOfLinkedList.middleNode(null));
        assertEquals(9, MiddleOfLinkedList.middleNode(fromArray(9)).val);
        assertNull(MiddleOfLinkedList.middleNodeTwoPass(null));
    }

    @Test
    void twoPassMatches() {
        assertEquals(3, MiddleOfLinkedList.middleNodeTwoPass(fromArray(1, 2, 3, 4, 5)).val);
        assertEquals(4, MiddleOfLinkedList.middleNodeTwoPass(fromArray(1, 2, 3, 4, 5, 6)).val);
    }
}
