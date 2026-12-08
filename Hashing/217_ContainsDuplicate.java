import java.util.HashSet;

/**
 * LeetCode 217. Contains Duplicate
 *
 * Link:       https://leetcode.com/problems/contains-duplicate/
 * Difficulty: Easy
 * Topic:      Hashing
 * Status:     Solved (80/80 testcases passed | 18 ms | 107.76 MB)
 *
 * Approach:
 *   Maintain a HashSet of seen integers while iterating through nums.
 *   If an element is already in the set, return true immediately; otherwise
 *   insert it and return false if the loop completes without duplicates.
 *
 * Complexity:
 *   Time:  O(n) average - single pass with O(1) average HashSet lookup/insertion
 *   Space: O(n) - stores up to n distinct elements in the HashSet
 */
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }
}
