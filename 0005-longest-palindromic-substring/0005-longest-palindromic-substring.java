class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";

        int start = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            // Odd length palindromes (e.g., "aba")
            int len1 = expandAroundCenter(s, i, i);
            // Even length palindromes (e.g., "abba")
            int len2 = expandAroundCenter(s, i, i + 1);

            int maxCurrent = Math.max(len1, len2);

            if (maxCurrent > maxLen) {
                maxLen = maxCurrent;
                // Calculate the start index based on center 'i' and length 'maxCurrent'
                start = i - (maxCurrent - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Length of the palindrome found: (right - 1) - (left + 1) + 1
        return right - left - 1;
    }
}