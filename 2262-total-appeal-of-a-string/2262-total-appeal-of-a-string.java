import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            
            // Number of substrings where s[i] is the leftmost occurrence of char c
            long leftChoices = i - lastSeen[c];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            lastSeen[c] = i;
        }
        
        return totalAppeal;
    }
}