class MinStack {

    Deque<Integer> deque;
    TreeSet<Integer> set;
    public MinStack() {
        deque = new ArrayDeque<>();
    }
    
    public void push(int val) {
        deque.push(val);
    }
    
    public void pop() {
        int val = deque.pop();
    }
    
    public int top() {
        return deque.peek();
    }
    
    public int getMin() {
        int min = Integer.MAX_VALUE;
        Deque<Integer> temp = new ArrayDeque<>();
        while (deque.size() != 0){
            int val = deque.pop();
            min = Math.min(min, val);
            temp.push(val);
        }
        while (temp.size() != 0) {
            deque.push(temp.pop());
        }
        return min;
    }
}
