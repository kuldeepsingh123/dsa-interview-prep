package com.kuldeep.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 20. Valid Parentheses (Easy): https://leetcode.com/problems/valid-parentheses/
 *
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if
 * it is valid: open brackets must be closed by the same type of bracket, in the correct order,
 * and every close bracket has a corresponding open bracket.
 *
 * Example 1: Input: s = "()"  Output: true
 * Example 2: Input: s = "()[]{}"  Output: true
 * Example 3: Input: s = "(]"  Output: false
 * Example 4: Input: s = "([])"  Output: true
 * Example 5: Input: s = "([)]"  Output: false
 *
 * Constraints: 1 <= s.length <= 10^4; s consists of parentheses only '()[]{}'
 *
 * Approach: Stack. On an opening bracket push the closer we now expect; on a closing bracket
 * the top of the stack must be exactly that closer. The stack must be empty at the end.
 * Time: O(n)  Space: O(n)
 */
public final class ValidParentheses {

    private ValidParentheses() {
    }

    public static boolean isValid(String s) {
        Deque<Character> expected = new ArrayDeque<>(); // ArrayDeque, not the legacy Stack class
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '(' -> expected.push(')');
                case '[' -> expected.push(']');
                case '{' -> expected.push('}');
                default -> {
                    if (expected.isEmpty() || expected.pop() != ch) {
                        return false;
                    }
                }
            }
        }
        return expected.isEmpty(); // any leftover opener was never closed
    }
}
