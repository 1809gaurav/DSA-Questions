class Solution {
    public long[] resultArray(int[] nums, int k) {
        long[] ans = new long[k];
        // dp[r] stores the count of subarrays ending at the current index
        // whose product modulo k is equal to r.
        long[] dp = new long[k];

        for (int num : nums) {
            long[] nextDp = new long[k];
            int val = num % k;

            // Single-element subarray [num]
            nextDp[val]++;

            // Extend existing subarrays ending at the previous index
            for (int r = 0; r < k; r++) {
                if (dp[r] > 0) {
                    int newRem = (int) ((1L * r * val) % k);
                    nextDp[newRem] += dp[r];
                }
            }

            // Accumulate counts into the global answer array
            for (int r = 0; r < k; r++) {
                ans[r] += nextDp[r];
            }

            dp = nextDp;
        }

        return ans;
    }
}