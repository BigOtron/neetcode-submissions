

class Solution {

    // public static void main(String[] args) {
    //     Solution solution = new Solution();
    //     System.out.println(solution.isValid("[]"));
    // }



    public boolean isValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>(s.length());
        for (int i = 0; i < s.length(); i++) {
            char curChar = s.charAt(i);
            if (curChar == '(' || curChar == '[' || curChar == '{') {
                stack.push(curChar);
            } else {
                if (!stack.isEmpty()) {
                    char leftPart = stack.pop();
                    if ( (curChar == ')' && leftPart != '(') ||
                            (curChar == '}' && leftPart != '{') ||
                            (curChar == ']' && leftPart != '[') ) {
                        return false;
                    }
                } else {
                    return false;
                }
            }

        }
        return stack.isEmpty();
    }
}
