package problems;

import java.util.HashMap;
import java.util.Map;

/** LeetCode 1 - Two Sum. O(n) time, O(n) space: one pass with a value->index map. */
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long complement = (long) target - nums[i];
            Integer j = complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    ? seen.get((int) complement) : null;
            if (j != null) return new int[]{j, i};
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("no solution");
    }
}
