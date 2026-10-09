class Solution {
    public int minInsertions(String s) {
        int insertions = 0;
        int openNeeded = 0; // Number of ')' needed
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (c == '(') {
                // If openNeeded is odd, the previous '(' only got one ')' matching.
                // We must insert one ')' now to finish that pair.
                if (openNeeded % 2 != 0) {
                    insertions++;
                    openNeeded--;
                }
                openNeeded += 2; // Every '(' needs two ')'
            } else { // c == ')'
                openNeeded--;
                
                // Extra ')' encountered without an unmatched '('
                if (openNeeded < 0) {
                    insertions++; // Insert missing '('
                    openNeeded += 2; // The inserted '(' accounts for two ')', one is consumed
                }
            }
        }
        
        return insertions + openNeeded;
    }
}