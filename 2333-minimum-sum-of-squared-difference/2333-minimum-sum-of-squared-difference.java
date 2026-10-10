import java.util.List;
import java.util.Arrays;

class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        long totalK = (long) k1 + (long) k2;
        
        int maxVal = 0;
        int[] diffs = new int[n];
        long totalDiffSum = 0;
        
        for (int i = 0; i < n; i++) {
            diffs[i] = Math.abs(nums1[i] - nums2[i]);
            totalDiffSum += diffs[i];
            if (diffs[i] > maxVal) {
                maxVal = diffs[i];
            }
        }
        
        // If we have enough budget to make all differences 0
        if (totalDiffSum <= totalK) {
            return 0;
        }
        
        // Frequency array for differences
        int[] count = new int[maxVal + 2];
        for (int d : diffs) {
            count[d]++;
        }
        
        // Greedily reduce the largest differences from maxVal down to 1
        for (int d = maxVal; d > 0; d--) {
            if (count[d] == 0) continue;
            
            long opsNeeded = count[d];
            if (totalK >= opsNeeded) {
                totalK -= opsNeeded;
                count[d] -= opsNeeded;
                count[d - 1] += opsNeeded;
            } else {
                // Partial reduction
                count[d] -= (int) totalK;
                count[d - 1] += (int) totalK;
                totalK = 0;
                break;
            }
        }
        
        // Calculate the final sum of squared differences
        long ans = 0;
        for (int d = 0; d <= maxVal; d++) {
            if (count[d] > 0) {
                ans += (long) count[d] * d * d;
            }
        }
        
        return ans;
    }
}