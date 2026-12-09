package problems;

import java.util.HashMap;
import java.util.Map;
import java.util.PrimitiveIterator;

/** LeetCode 3 - Sliding window over Unicode code points. O(n) time. */
public class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s) {
        Map<Integer, Integer> last = new HashMap<>();
        int best = 0;
        int start = 0;
        int index = 0;
        PrimitiveIterator.OfInt codePoints = s.codePoints().iterator();
        while (codePoints.hasNext()) {
            Integer previous = last.put(codePoints.nextInt(), index);
            if (previous != null && previous >= start) {
                start = previous + 1;
            }
            best = Math.max(best, index - start + 1);
            index++;
        }
        return best;
    }
}
