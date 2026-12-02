
import java.util.*;

class Solution {

    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {

            // Add current element
            map.put(nums[right],
                map.getOrDefault(nums[right], 0) + 1);

            // Shrink window if distinct elements exceed k
            while (map.size() > k) {

                int num = nums[left];

                map.put(num, map.get(num) - 1);

                if (map.get(num) == 0) {
                    map.remove(num);
                }

                left++;
            }

            // Count valid subarrays
            count += right - left + 1;
        }

        return count;
    }
}
