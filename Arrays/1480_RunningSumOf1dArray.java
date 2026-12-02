/**
 * LeetCode 1480. Running Sum of 1d Array
 *
 * Link:       https://leetcode.com/problems/running-sum-of-1d-array/description/
 * Difficulty: Easy
 * Topic:      Arrays (Prefix Sum)
 * Status:     Solved (54/54 testcases passed | 0 ms | 43.84 MB)
 *
 * Approach:
 *   Compute the prefix sum in-place by accumulating nums[i - 1] into nums[i]
 *   from index 1 to nums.length - 1.
 *
 * Complexity:
 *   Time:  O(n) - single pass through the array
 *   Space: O(1) - in-place modification with constant auxiliary space
 */
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + nums[i];
        }
        return nums;
    }
}
