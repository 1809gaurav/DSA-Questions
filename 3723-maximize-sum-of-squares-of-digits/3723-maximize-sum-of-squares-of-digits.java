class Solution {
    public String maxSumOfSquares(int num, int sum) {
        // If the required sum exceeds the maximum possible sum (9 * num), no such integer exists.
        if (sum > (long) 9 * num) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        int nines = sum / 9;
        int remainder = sum % 9;
        
        // 1. Append as many 9s as possible to maximize the score
        for (int i = 0; i < nines; i++) {
            sb.append('9');
        }
        
        // 2. Append the remainder digit if any
        if (remainder > 0) {
            sb.append(remainder);
        }
        
        // 3. Fill the remaining spots with zeros to match length 'num'
        while (sb.length() < num) {
            sb.append('0');
        }
        
        return sb.toString();
    }
}