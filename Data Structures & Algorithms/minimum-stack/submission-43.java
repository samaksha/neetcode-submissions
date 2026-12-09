class MinStack {
    public Deque<Long> stack;
    long min = Integer.MAX_VALUE;

    public MinStack() {
        stack = new ArrayDeque<>();
    }
    
    public void push(long val) {
        stack.push(val - min);
        if(val < min) {
            min = val;
        }
    }
    
    public void pop() {
        if(stack.peek() <= 0) {
            min = min - stack.peek();
        }
        stack.pop();
    }
    
    public int top() {
        long top;
        if(stack.peek() <= 0) top = min;
        else top = min + stack.peek();
        return (int)top;
    }
    
    public int getMin() {
        return (int)min;
    }
}
