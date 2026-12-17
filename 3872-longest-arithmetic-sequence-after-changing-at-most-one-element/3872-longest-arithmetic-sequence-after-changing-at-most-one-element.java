class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        ans = Math.max(ans, right[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == nums[i + 1] - nums[i]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        for (int i = 0; i < n; i++) {
            // 1. Extend left arithmetic subarray ending at i - 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // 2. Extend right arithmetic subarray starting at i + 1
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // 3. Bridge left and right subarrays through index i
            if (i > 0 && i + 1 < n) {
                int span = nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    int d = span / 2;

                    int lLen = 1;
                    if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                        lLen = left[i - 1];
                    }

                    int rLen = 1;
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        rLen = right[i + 1];
                    }

                    ans = Math.max(ans, lLen + 1 + rLen);
                }
            }
        }

        return ans;
    }
}