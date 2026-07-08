class MyQueue {
Stack<Integer> st= new Stack<>();
Stack<Integer> helper= new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
        st.push(x);
    }
    
    public int pop() {
        while(st.size()>1)
        helper.push(st.pop());
        int fr=st.pop();
        while(helper.size()>0)
        st.push(helper.pop());
        return fr;
    }
    
    public int peek() {
        while(st.size()>1)
        helper.push(st.pop());
        int fr=st.peek();
        while(helper.size()>0)
        st.push(helper.pop());
        return fr;
    }
    
    public boolean empty() {
        return st.size()==0;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */