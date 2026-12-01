package dsa.arrayshashing;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum  (Easy)
 * Link: https://leetcode.com/problems/two-sum/
 * Pattern: hash map (complement lookup)
 *
 * Approach:
 *   Store value -> index as we scan. For each number, check whether
 *   target - num was already seen.
 *
 * Time:  O(n)
 * Space: O(n)
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
