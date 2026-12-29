import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;

            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 && (prereq[u] & mask) == prereq[u]) {
                    int nextMask = mask | (1 << u);
                    int val = dp[mask] + score[u] * pos;
                    if (val > dp[nextMask]) {
                        dp[nextMask] = val;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}