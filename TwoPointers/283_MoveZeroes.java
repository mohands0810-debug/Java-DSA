/**
 * LeetCode 283. Move Zeroes
 *
 * Link:       https://leetcode.com/problems/move-zeroes/description/
 * Difficulty: Easy
 * Topic:      TwoPointers
 * Status:     Solved (75/75 testcases passed | 3 ms | 47.27 MB)
 *
 * Approach:
 *   Use a slow write pointer (left) and a fast scan pointer (right). Whenever
 *   nums[right] is non-zero, swap it with nums[left] and advance left, keeping
 *   the relative order of non-zero elements intact while shifting zeroes right.
 *
 * Complexity:
 *   Time:  O(n) - single pass through nums
 *   Space: O(1) - in-place swaps with constant auxiliary space
 */
class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
}
