/**
 * LeetCode 125. Valid Palindrome
 *
 * Link:       https://leetcode.com/problems/valid-palindrome/description/
 * Difficulty: Easy
 * Topic:      Strings
 * Status:     Solved (494/494 testcases passed | 11 ms | 45.82 MB)
 *
 * Approach:
 *   Normalize the string by converting to lowercase and removing all
 *   non-alphanumeric characters, then verify palindrome symmetry with two
 *   inward-moving pointers.
 *
 * Complexity:
 *   Time:  O(n) - linear pass for normalization and two-pointer check
 *   Space: O(n) - intermediate normalized strings created by toLowerCase and replaceAll
 */
class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
