class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        
        // Iterate from 1 to n (1-indexed)
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                // nums is 0-indexed in Java, so index is i - 1
                totalSum += nums[i - 1] * nums[i - 1];
            }
        }
        
        return totalSum;
    }
}