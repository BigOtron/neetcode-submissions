class MinStack {
    
    private ArrayDeque<Integer> stack;
    private ArrayDeque<Integer> minStack;

    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            int minValue = minStack.peek();
            if (val < minValue) {
                minStack.push(val);
            } else {
                minStack.push(minValue);
            }
        }
    }
    
    public void pop() {
        // i am guaranteed that this method will be called on non-empty stack
        stack.pop();
        minStack.pop();
    }
    
    public int top() {
        // i am guaranteed that this method will be called on non-empty stack
        return stack.peek();
    }
    
    public int getMin() {
        // i am guaranteed that this method will be called on non-empty stack
        return minStack.peek();
        
    }
}
