class MinStack {

    Deque<Integer> stack;
    Deque<Integer> trace;
    TreeSet<Integer> set;
    public MinStack() {
        stack = new ArrayDeque<>();
        trace = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if (trace.size() == 0){
            trace.push(val);
        } else {
            int min = trace.peek();
            trace.push(min < val ? min : val);
        }
    }
    
    public void pop() {
        int val = stack.pop();
        trace.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return trace.peek();
    }
}
