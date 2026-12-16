import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int ans = 1;

        // Length of non-decreasing subarray ending at index i
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
            ans = Math.max(ans, left[i]);
        }

        // Length of non-decreasing subarray starting at index i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Try replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            int leftLen = (i > 0) ? left[i - 1] : 0;
            int rightLen = (i + 1 < n) ? right[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                // Cannot bridge both sides directly; pick the longer side + replaced element
                ans = Math.max(ans, Math.max(leftLen + 1, rightLen + 1));
            } else {
                // Can choose nums[i] in [nums[i - 1], nums[i + 1]] to connect both runs
                ans = Math.max(ans, leftLen + rightLen + 1);
            }
        }

        return ans;
    }
}