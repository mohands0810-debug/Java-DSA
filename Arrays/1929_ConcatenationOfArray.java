/**
 * LeetCode 1929. Concatenation of Array
 *
 * Link:       https://leetcode.com/problems/concatenation-of-array/description/
 * Difficulty: Easy
 * Topic:      Arrays
 * Status:     Solved (92/92 testcases passed | 1 ms | 46.86 MB)
 *
 * Approach:
 *   Allocate an array of size 2 * nums.length and populate index i using
 *   nums[i % nums.length] so the original array is repeated twice.
 *
 * Complexity:
 *   Time:  O(n) - single pass of 2n elements where n is nums.length
 *   Space: O(1) - constant auxiliary space (excluding the output array)
 */
class Solution {
    public int[] getConcatenation(int[] nums) {
        int ans[] = new int[nums.length * 2];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = nums[i % nums.length];
        }
        return ans;
    }
}
