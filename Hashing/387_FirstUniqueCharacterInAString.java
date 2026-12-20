import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 387. First Unique Character in a String
 *
 * Link:       https://leetcode.com/problems/first-unique-character-in-a-string/description/
 * Difficulty: Easy
 * Topic:      Hashing
 * Status:     Solved (107/107 testcases passed | 32 ms | 45.99 MB)
 *
 * Approach:
 *   Count character frequencies in a HashMap during a first pass over s.
 *   In a second pass, scan s by index and return the first index whose
 *   character has a frequency of 1, or -1 if none exists.
 *
 * Complexity:
 *   Time:  O(n) average - two linear passes over the string
 *   Space: O(n) - char array copy from toCharArray() (HashMap itself is O(min(n, k)))
 */
class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}
