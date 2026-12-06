/**
 * LeetCode 42. Trapping Rain Water
 *
 * Link:       https://leetcode.com/problems/trapping-rain-water/
 * Difficulty: Hard
 * Topic:      Two Pointers
 * Status:     Solved (326/326 testcases passed | 1 ms | 47.36 MB)
 *
 * Approach:
 *   Use two pointers (left and right) starting from both ends with running
 *   leftMax and rightMax bounds. Always advance the side with the smaller
 *   maximum bound, update its max, and accumulate trapped water as
 *   (bound - height[ptr]).
 *
 * Complexity:
 *   Time:  O(n) - single pass as left and right pointers converge
 *   Space: O(1) - constant auxiliary space for pointers and max bounds
 */
class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];
        int water = 0;
        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            }
        }
        return water;
    }
}
