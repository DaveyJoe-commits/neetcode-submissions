class MyStack {
    Queue<Integer> myQueue;

    public MyStack() {
        myQueue = new ArrayDeque<Integer>();
    }
    
    public void push(int x) {
        myQueue.add(x);
        for(int i=0; i<myQueue.size()-1; i++){
            int removedElement = myQueue.remove();
            myQueue.add(removedElement);
        }
    }
    
    public int pop() {
        return myQueue.remove();
    }
    
    public int top() {
        return myQueue.element();
    }
    
    public boolean empty() {
        return myQueue.size()==0;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */