/**
 * LeetCode 704. Binary Search
 *
 * Link:       https://leetcode.com/problems/binary-search/description/
 * Difficulty: Easy
 * Topic:      BinarySearch
 * Status:     Solved (47/47 testcases passed | 0 ms | 47.82 MB)
 *
 * Approach:
 *   Maintain inclusive search bounds [low, high] on the sorted array. At each
 *   step, compare nums[mid] with target and discard the half that cannot
 *   contain target until found or the range is empty.
 *
 * Complexity:
 *   Time:  O(log n) - search interval is halved on each iteration
 *   Space: O(1) - constant auxiliary space for index variables
 */
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0, high = n - 1, mid = 0;
        while (low <= high) {
            mid = (low + high) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }
}
