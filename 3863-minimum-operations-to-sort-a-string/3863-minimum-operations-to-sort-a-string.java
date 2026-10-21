class Solution {
    public int minOperations(String s) {
        int n = s.length();
        
        // Check if already sorted
        boolean sorted = true;
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) > s.charAt(i + 1)) {
                sorted = false;
                break;
            }
        }
        if (sorted) {
            return 0;
        }
        
        // If length is 2 and not sorted, impossible
        if (n == 2) {
            return -1;
        }
        
        // Find min and max characters
        char mn = s.charAt(0);
        char mx = s.charAt(0);
        for (int i = 1; i < n; i++) {
            char c = s.charAt(i);
            if (c < mn) mn = c;
            if (c > mx) mx = c;
        }
        
        char first = s.charAt(0);
        char last = s.charAt(n - 1);
        
        // If minimum is at the start or maximum is at the end
        if (first == mn || last == mx) {
            return 1;
        }
        
        // If minimum or maximum is anywhere in the interior
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == mn || s.charAt(i) == mx) {
                return 2;
            }
        }
        
        // If minimum is at the end and maximum is at the start
        return 3;
    }
}