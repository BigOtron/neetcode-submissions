class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        Set<String> operators = Set.of("+", "-", "*", "/");
        for (String token : tokens) {
            if (operators.contains(token)) {
                int rightOperand = stack.pop();
                int leftOperand = stack.pop();
                int result = 0;
                if ("+".equals(token)) {
                    result = leftOperand + rightOperand;
                } else if ("-".equals(token)) {
                    result = leftOperand - rightOperand;
                } else if ("*".equals(token)) {
                    result = leftOperand * rightOperand;
                } else {
                    result = leftOperand / rightOperand;
                }
                stack.push(result);
            } else {
                stack.push(Integer.valueOf(token));
            }
        }
        return stack.pop();
    }
}
