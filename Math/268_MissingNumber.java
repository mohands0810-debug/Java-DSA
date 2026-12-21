/**
 * LeetCode 268. Missing Number
 *
 * Link:       https://leetcode.com/problems/missing-number/description/
 * Difficulty: Easy
 * Topic:      Math
 * Status:     Solved (122/122 testcases passed | 0 ms | 46.90 MB)
 *
 * Approach:
 *   Initialize res to n (nums.length). For each index i from 0 to n - 1, add
 *   (i - nums[i]) to res. Every number present in both [0, n] and nums cancels
 *   out, leaving only the missing value while avoiding large intermediate sums.
 *
 * Complexity:
 *   Time:  O(n) - single pass through nums
 *   Space: O(1) - constant auxiliary space for res and loop index
 */
class Solution {
    public int missingNumber(int[] nums) {
        int res = nums.length;

        for (int i = 0; i < nums.length; i++) {
            res += i - nums[i];
        }
        return res;
    }
}
