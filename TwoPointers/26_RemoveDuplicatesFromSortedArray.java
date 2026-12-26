/**
 * LeetCode 26. Remove Duplicates from Sorted Array
 *
 * Link:       https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/
 * Difficulty: Easy
 * Topic:      TwoPointers
 * Status:     Solved (362/362 testcases passed | 1 ms | 46.34 MB)
 *
 * Approach:
 *   Use a slow write pointer (i) starting at 1 and a fast scan pointer (j)
 *   starting at 1. Whenever nums[j] differs from the last unique element at
 *   nums[i - 1], copy nums[j] to nums[i] and increment i.
 *
 * Complexity:
 *   Time:  O(n) - single pass through nums
 *   Space: O(1) - in-place compaction with constant auxiliary space
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int i = 1;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }

        return i;
    }
}
