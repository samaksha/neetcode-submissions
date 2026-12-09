class MinStack {
    public Stack<Integer> stack;
    public Stack<Integer> min;

    public MinStack() {
        stack = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(min.size() == 0 || min.peek() >= val) {
            min.push(val);
        }
        return;
    }
    
    public void pop() {
        int popped = stack.pop();
        if(min.size() > 0 && min.peek() == popped) {
            min.pop();
        }
        return;
    }
    
    public int top() {
        return stack.peek();
        
    }
    
    public int getMin() {
        return min.peek();
    }
}
