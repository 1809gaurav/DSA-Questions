class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // If s is already longer than t, it can never be a subsequence of t
        if (n > m) {
            return false;
        }

        // pref[i] = earliest index in t where s[0..i] can be matched as a subsequence (-1 if impossible)
        int[] pref = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                pref[i] = tPtr;
                tPtr++;
            } else {
                pref[i] = -1;
            }
        }

        // If the entire string s already matches without any replacement, return true
        if (pref[n - 1] != -1) {
            return true;
        }

        // suff[i] = latest index in t where s[i..n-1] can be matched as a subsequence (-1 if impossible)
        int[] suff = new int[n];
        tPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tPtr >= 0 && t.charAt(tPtr) != s.charAt(i)) {
                tPtr--;
            }
            if (tPtr >= 0) {
                suff[i] = tPtr;
                tPtr--;
            } else {
                suff[i] = -1;
            }
        }

        // Case 1: Replace the first character s[0]
        // Needs at least one character in t before suff[1] (i.e., suff[1] > 0)
        if (n == 1 || (suff[1] != -1 && suff[1] > 0)) {
            return true;
        }

        // Case 2: Replace the last character s[n - 1]
        // Needs at least one character in t after pref[n - 2] (i.e., pref[n - 2] < m - 1)
        if (pref[n - 2] != -1 && pref[n - 2] < m - 1) {
            return true;
        }

        // Case 3: Replace a middle character s[i] (0 < i < n - 1)
        // Needs at least one index in t strictly between pref[i - 1] and suff[i + 1]
        for (int i = 1; i < n - 1; i++) {
            int left = pref[i - 1];
            int right = suff[i + 1];
            if (left != -1 && right != -1 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}