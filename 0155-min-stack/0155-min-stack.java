class MinStack {
    private Stack<Long> st;
    private long mini;
    public MinStack() {
        st=new Stack<>();
        mini=Long.MIN_VALUE;
    }
    
    public void push(int value) {
        long val=value;
        if(st.isEmpty()){
            mini=val;
            st.push(val);
        }
        else{
            if(val>=mini){
                st.push(val);
            }
            else{
                st.push(2*val-mini);
                mini=val;
            }
        }
    }
    
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        long x=st.pop();
        if(x<mini){
            mini=2L*mini-x;
        }
    }
    
    public int top() {
        if(st.isEmpty()){
            return -1;
        }
        long x=st.peek();
        if(x<mini){
            return (int)mini;
        }
        return (int) x;
    }
    
    public int getMin() {
        if(st.isEmpty()){
            return -1;
        }
        return (int)mini;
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