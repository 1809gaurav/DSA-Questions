import java.util.List;

class Solution {
    public int maxSum(List<Integer> nums, int k) {
        long MOD = 1_000_000_007;
        int[] bitCounts = new int[30];
        
        // Count set bits at each position (0 to 29)
        for (int num : nums) {
            for (int j = 0; j < 30; j++) {
                if (((num >> j) & 1) == 1) {
                    bitCounts[j]++;
                }
            }
        }
        
        // Construct the k numbers greedily and compute the sum of squares
        long ans = 0;
        for (int i = 0; i < k; i++) {
            long val = 0;
            for (int j = 0; j < 30; j++) {
                if (i < bitCounts[j]) {
                    val |= (1L << j);
                }
            }
            ans = (ans + (val * val) % MOD) % MOD;
        }
        
        return (int) ans;
    }
}