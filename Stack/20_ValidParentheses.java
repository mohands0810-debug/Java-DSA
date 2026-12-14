import java.util.Stack;

/**
 * LeetCode 20. Valid Parentheses
 *
 * Link:       https://leetcode.com/problems/valid-parentheses/description/
 * Difficulty: Easy
 * Topic:      Stack
 * Status:     Solved (103/103 testcases passed | 4 ms | 42.83 MB)
 *
 * Approach:
 *   Scan the string character by character using a Stack. Whenever the current
 *   character forms a valid closing pair with the top of the stack, pop the
 *   opening bracket; otherwise push the current character. The string is valid
 *   if and only if the stack is empty at the end.
 *
 * Complexity:
 *   Time:  O(n) - single pass over the string, each character pushed/popped at most once
 *   Space: O(n) - stack holds up to n characters in the worst case
 */
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);
            if (!stack.isEmpty()) {
                char last = stack.peek();
                if (isPair(last, cur)) {
                    stack.pop();
                    continue;
                }
            }
            stack.push(cur);
        }
        return stack.isEmpty();
    }

    private boolean isPair(char last, char cur) {
        return (last == '(' && cur == ')')
                || (last == '{' && cur == '}')
                || (last == '[' && cur == ']');
    }
}
