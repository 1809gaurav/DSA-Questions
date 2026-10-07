import java.util.*;

class Solution {
    public List<String> removeInvalidParentheses(String s) {
        int leftToRemove = 0;
        int rightToRemove = 0;

        // Calculate the minimum number of '(' and ')' that must be removed
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                leftToRemove++;
            } else if (ch == ')') {
                if (leftToRemove > 0) {
                    leftToRemove--;
                } else {
                    rightToRemove++;
                }
            }
        }

        Set<String> resultSet = new HashSet<>();
        backtrack(s, 0, 0, 0, leftToRemove, rightToRemove, new StringBuilder(), resultSet);
        return new ArrayList<>(resultSet);
    }

    private void backtrack(String s, int index, int openCount, int closeCount,
                           int leftRem, int rightRem, StringBuilder expression, Set<String> result) {
        if (index == s.length()) {
            if (leftRem == 0 && rightRem == 0) {
                result.add(expression.toString());
            }
            return;
        }

        char currentChar = s.charAt(index);
        int len = expression.length();

        // Option 1: Remove current parenthesis (if possible)
        if (currentChar == '(' && leftRem > 0) {
            backtrack(s, index + 1, openCount, closeCount, leftRem - 1, rightRem, expression, result);
        } else if (currentChar == ')' && rightRem > 0) {
            backtrack(s, index + 1, openCount, closeCount, leftRem, rightRem - 1, expression, result);
        }

        // Option 2: Keep current character
        expression.append(currentChar);

        if (currentChar != '(' && currentChar != ')') {
            backtrack(s, index + 1, openCount, closeCount, leftRem, rightRem, expression, result);
        } else if (currentChar == '(') {
            backtrack(s, index + 1, openCount + 1, closeCount, leftRem, rightRem, expression, result);
        } else if (closeCount < openCount) { // Only keep ')' if valid balance is maintained
            backtrack(s, index + 1, openCount, closeCount + 1, leftRem, rightRem, expression, result);
        }

        // Backtrack
        expression.setLength(len);
    }
}