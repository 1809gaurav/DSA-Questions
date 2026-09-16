class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] charMap = new int[128];
        java.util.Arrays.fill(charMap, -1);
        
        int left = 0;
        int maxLen = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (charMap[ch] >= left) {
                left = charMap[ch] + 1;
            }
            charMap[ch] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
}