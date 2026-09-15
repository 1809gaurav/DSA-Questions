class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int[] dp = new int[n + 1];

        for (int i = 0; i < n; i++) {
            // Carry forward the best answer from the previous state
            dp[i + 1] = Math.max(dp[i + 1], dp[i]);

            // Check for a palindrome of length k ending at i
            if (i - k + 1 >= 0 && isPalindrome(s, i - k + 1, i)) {
                dp[i + 1] = Math.max(dp[i + 1], dp[i - k + 1] + 1);
            }
            // Check for a palindrome of length k + 1 ending at i
            if (i - k >= 0 && isPalindrome(s, i - k, i)) {
                dp[i + 1] = Math.max(dp[i + 1], dp[i - k] + 1);
            }
        }

        return dp[n];
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}