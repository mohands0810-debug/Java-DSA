/**
 * LeetCode 344. Reverse String
 *
 * Link:       https://leetcode.com/problems/reverse-string/description/
 * Difficulty: Easy
 * Topic:      TwoPointers
 * Status:     Solved (477/477 testcases passed | 1 ms | 48.32 MB)
 *
 * Approach:
 *   Place two pointers at both ends of the char array, swap the characters at
 *   l and r, and move both pointers inward until they meet or cross.
 *
 * Complexity:
 *   Time:  O(n) - performs floor(n / 2) swaps across the array
 *   Space: O(1) - in-place reversal with constant auxiliary space
 */
class Solution {
    public void reverseString(char[] s) {
        // Intuition: swap the ends, move both pointers inward
        int l = 0;
        int r = s.length - 1;
        while (l < r) {
            char temp = s[l];
            s[l] = s[r];
            s[r] = temp;
            l++;
            r--;
        }
    }
}
