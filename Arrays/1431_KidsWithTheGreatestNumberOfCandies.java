import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 1431. Kids With the Greatest Number of Candies
 *
 * Link:       https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/description/
 * Difficulty: Easy
 * Topic:      Arrays
 * Status:     Solved (103/103 testcases passed | 1 ms | 43.36 MB)
 *
 * Approach:
 *   Find the maximum number of candies any kid currently has in a first pass.
 *   In a second pass, check whether candy + extraCandies >= maxCandies for each kid.
 *
 * Complexity:
 *   Time:  O(n) - two linear passes through candies
 *   Space: O(1) - constant auxiliary space (excluding the output list)
 */
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies = 0;
        for (int candy : candies) {
            maxCandies = Math.max(maxCandies, candy);
        }
        List<Boolean> result = new ArrayList<>();
        for (int candy : candies) {
            if (candy + extraCandies >= maxCandies) {
                result.add(true);
            } else {
                result.add(false);
            }
        }
        return result;
    }
}
