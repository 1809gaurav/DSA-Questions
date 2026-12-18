class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefN = new long[n + 1];
        long[] prefC = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefN[i + 1] = prefN[i] + nums[i];
            prefC[i + 1] = prefC[i] + cost[i];
        }

        long totalCostPref = prefC[n];
        long[] dp = new long[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            long best = Long.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                long subCost = prefC[i] - prefC[j];
                long kPenalty = totalCostPref - prefC[j];
                long candidate = dp[j] + prefN[i] * subCost + (long) k * kPenalty;
                if (candidate < best) {
                    best = candidate;
                }
            }
            dp[i] = best;
        }

        return dp[n];
    }
}