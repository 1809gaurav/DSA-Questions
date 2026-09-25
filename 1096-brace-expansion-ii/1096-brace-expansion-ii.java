import java.util.*;

class Solution {
    public List<String> braceExpansionII(String expression) {
        Stack<Set<String>> operandStack = new Stack<>();
        Stack<Character> operatorStack = new Stack<>();
        
        int n = expression.length();
        for (int i = 0; i < n; i++) {
            char c = expression.charAt(i);
            
            // Insert implicit multiplication/concatenation operator '.'
            if (i > 0) {
                char prev = expression.charAt(i - 1);
                if ((Character.isLowerCase(prev) || prev == '}') && 
                    (Character.isLowerCase(c) || c == '{')) {
                    
                    while (!operatorStack.isEmpty() && operatorStack.peek() == '.') {
                        evaluate(operandStack, operatorStack.pop());
                    }
                    operatorStack.push('.');
                }
            }
            
            if (Character.isLowerCase(c)) {
                Set<String> set = new HashSet<>();
                set.add(String.valueOf(c));
                operandStack.push(set);
            } else if (c == '{') {
                operatorStack.push(c);
            } else if (c == ',') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '{') {
                    evaluate(operandStack, operatorStack.pop());
                }
                operatorStack.push(',');
            } else if (c == '}') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '{') {
                    evaluate(operandStack, operatorStack.pop());
                }
                operatorStack.pop(); // Remove matching '{'
            }
        }
        
        while (!operatorStack.isEmpty()) {
            evaluate(operandStack, operatorStack.pop());
        }
        
        List<String> result = new ArrayList<>(operandStack.pop());
        Collections.sort(result);
        return result;
    }

    private void evaluate(Stack<Set<String>> stack, char op) {
        Set<String> right = stack.pop();
        Set<String> left = stack.pop();
        Set<String> res = new HashSet<>();
        
        if (op == '.') { // Concatenation / Cartesian Product
            for (String l : left) {
                for (String r : right) {
                    res.add(l + r);
                }
            }
        } else if (op == ',') { // Union
            res.addAll(left);
            res.addAll(right);
        }
        
        stack.push(res);
    }
}