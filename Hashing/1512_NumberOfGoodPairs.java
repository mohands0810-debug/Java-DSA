/**
 * LeetCode 1512. Number of Good Pairs
 *
 * Link:       https://leetcode.com/problems/number-of-good-pairs/description/
 * Difficulty: Medium
 * Topic:      Hashing (Frequency Counting)
 * Status:     Solved (49/49 testcases passed | 0 ms | 42.45 MB)
 *
 * Approach:
 *   Maintain a frequency array of size 101 (matching 1 <= nums[i] <= 100).
 *   For each element a, add the count of previously seen occurrences of a
 *   to the answer, then increment its frequency.
 *
 * Complexity:
 *   Time:  O(n) - single pass through the array
 *   Space: O(1) - fixed-size frequency array of length 101
 */
class Solution {
    public int numIdenticalPairs(int[] A) {
        int ans = 0, cnt[] = new int[101];
        for (int a : A) {
            ans += cnt[a]++;
        }
        return ans;
    }
}
