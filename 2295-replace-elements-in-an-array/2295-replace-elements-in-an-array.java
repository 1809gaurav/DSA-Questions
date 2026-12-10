import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map each number to its current index in nums
        Map<Integer, Integer> indexMap = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        // Apply each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap.get(oldVal);
            nums[idx] = newVal;

            // Update the index mapping
            indexMap.remove(oldVal);
            indexMap.put(newVal, idx);
        }

        return nums;
    }
}