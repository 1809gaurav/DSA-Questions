class Solution {
    public int minAddToMakeValid(String s) {
        int openNeeded = 0;
        int balance = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                balance++;
            } else { // c == ')'
                if (balance > 0) {
                    balance--;
                } else {
                    openNeeded++;
                }
            }
        }

        return openNeeded + balance;
    }
}