class MinStack {
    class Pair {
        int value;
        int min;

        Pair(int value , int min) {
            this.value = value;
            this.min = min;
        }
    }

    Stack<Pair> st;

    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int value) {
        if(st.isEmpty()) {
            st.push(new Pair(value , value));
        } else {
            int min = st.peek().min;
            min = Math.min(min , value);
            st.push(new Pair(value , min));
        }
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek().value;
    }
    
    public int getMin() {
        Pair p = st.peek();
        return p.min;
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