/**
 * LeetCode 242. Valid Anagram
 *
 * Link:       https://leetcode.com/problems/valid-anagram/description/
 * Difficulty: Easy
 * Topic:      Strings
 * Status:     Solved (56/56 testcases passed | 6 ms | 43.98 MB)
 *
 * Approach:
 *   Return false immediately if string lengths differ. Use a fixed 26-element
 *   frequency array, incrementing counts for characters in s and decrementing
 *   for characters in t, then verify all frequencies return to zero.
 *
 * Complexity:
 *   Time:  O(n) - single pass over both strings plus constant 26-letter check
 *   Space: O(1) - fixed-size int[26] frequency array
 */
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
