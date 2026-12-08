class MinStack {

    private int min; 
    private Stack<Integer> minStack;
    private Stack<Integer> minimums;

    public MinStack() {
        this.min = Integer.MAX_VALUE;
        this.minStack = new Stack<>();
        this.minimums = new Stack<>();
    }
    
    public void push(int value) {
        this.minStack.push(value);
        if(value <= min) {
            this.min = value;
            minimums.push(value);
        }
    }
    
    public void pop() {

        int popped = minStack.pop();

        if(popped == min) {
            minimums.pop();
            if(minimums.size() > 0) {
                min = minimums.peek();
            }
            else {
                min = Integer.MAX_VALUE;
            }
            
        }
    }
    
    public int top() {
        return this.minStack.peek();
    }
    
    public int getMin() {
        return this.min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */