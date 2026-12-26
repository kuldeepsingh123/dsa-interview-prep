package com.kuldeep.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("20. Valid Parentheses (Easy)")
class ValidParenthesesTest {

    @Test
    @DisplayName("\"()\" -> true")
    void example1() {
        assertTrue(ValidParentheses.isValid("()"));
    }

    @Test
    @DisplayName("\"()[]{}\" -> true")
    void example2() {
        assertTrue(ValidParentheses.isValid("()[]{}"));
    }

    @Test
    @DisplayName("\"(]\" -> false (wrong type)")
    void example3() {
        assertFalse(ValidParentheses.isValid("(]"));
    }

    @Test
    @DisplayName("\"([])\" -> true (nested)")
    void example4() {
        assertTrue(ValidParentheses.isValid("([])"));
    }

    @Test
    @DisplayName("\"([)]\" -> false (wrong order)")
    void example5() {
        assertFalse(ValidParentheses.isValid("([)]"));
    }

    @Test
    @DisplayName("\"(\" and \"((\" -> false (never closed)")
    void unclosedOpener() {
        assertFalse(ValidParentheses.isValid("("));
        assertFalse(ValidParentheses.isValid("(("));
    }

    @Test
    @DisplayName("\"]\" and \"())\" -> false (nothing to close)")
    void closerWithoutOpener() {
        assertFalse(ValidParentheses.isValid("]"));
        assertFalse(ValidParentheses.isValid("())"));
    }

    @Test
    @DisplayName("\"{[()()]}\" -> true")
    void deepNesting() {
        assertTrue(ValidParentheses.isValid("{[()()]}"));
    }
}
