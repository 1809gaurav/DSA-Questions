import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Set<String> memo = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Set<String> memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        String state = i + "," + j + "," + diff;
        if (memo.contains(state)) {
            return false;
        }

        // Case 1: s1 has surplus characters; advance s2
        if (diff > 0 && j < m) {
            char c = s2.charAt(j);
            if (Character.isDigit(c)) {
                for (int[] next : parseNumbers(s2, j)) {
                    if (dfs(s1, s2, i, next[1], diff - next[0], memo)) {
                        return true;
                    }
                }
            } else {
                if (dfs(s1, s2, i, j + 1, diff - 1, memo)) {
                    return true;
                }
            }
        }
        // Case 2: s2 has surplus characters; advance s1
        else if (diff < 0 && i < n) {
            char c = s1.charAt(i);
            if (Character.isDigit(c)) {
                for (int[] next : parseNumbers(s1, i)) {
                    if (dfs(s1, s2, next[1], j, diff + next[0], memo)) {
                        return true;
                    }
                }
            } else {
                if (dfs(s1, s2, i + 1, j, diff + 1, memo)) {
                    return true;
                }
            }
        }
        // Case 3: Aligned (diff == 0)
        else if (diff == 0 && i < n && j < m) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(j);

            if (!Character.isDigit(c1) && !Character.isDigit(c2)) {
                if (c1 == c2 && dfs(s1, s2, i + 1, j + 1, 0, memo)) {
                    return true;
                }
            }
            if (Character.isDigit(c1)) {
                for (int[] next : parseNumbers(s1, i)) {
                    if (dfs(s1, s2, next[1], j, next[0], memo)) {
                        return true;
                    }
                }
            }
            if (Character.isDigit(c2)) {
                for (int[] next : parseNumbers(s2, j)) {
                    if (dfs(s1, s2, i, next[1], -next[0], memo)) {
                        return true;
                    }
                }
            }
        }

        memo.add(state);
        return false;
    }

    // Returns pairs of [parsedValue, nextIndex] for 1..3 consecutive digits.
    private List<int[]> parseNumbers(String s, int start) {
        List<int[]> res = new ArrayList<>();
        int val = 0;
        for (int k = start; k < s.length() && k - start < 3; k++) {
            char c = s.charAt(k);
            if (!Character.isDigit(c)) {
                break;
            }
            val = val * 10 + (c - '0');
            res.add(new int[]{val, k + 1});
        }
        return res;
    }
}