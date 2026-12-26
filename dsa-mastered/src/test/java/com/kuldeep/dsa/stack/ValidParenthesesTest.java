package com.kuldeep.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidParenthesesTest {

    @Test
    void example1() {
        assertTrue(ValidParentheses.isValid("()"));
    }

    @Test
    void example2() {
        assertTrue(ValidParentheses.isValid("()[]{}"));
    }

    @Test
    void example3() {
        assertFalse(ValidParentheses.isValid("(]"));
    }

    @Test
    void example4() {
        assertTrue(ValidParentheses.isValid("([])"));
    }

    @Test
    void example5() {
        assertFalse(ValidParentheses.isValid("([)]"));
    }

    @Test
    void unclosedOpener() {
        assertFalse(ValidParentheses.isValid("("));
        assertFalse(ValidParentheses.isValid("(("));
    }

    @Test
    void closerWithoutOpener() {
        assertFalse(ValidParentheses.isValid("]"));
        assertFalse(ValidParentheses.isValid("())"));
    }

    @Test
    void deepNesting() {
        assertTrue(ValidParentheses.isValid("{[()()]}"));
    }
}
