class MinStack {
     int top = -1 , min_top = -1;
        int[] stack = new int[30000];
        int[] min_stack = new int[30000];

    public MinStack() {
       

    }
    
    public void push(int val) {
        top++;
        stack[top] = val;

        if( min_top == -1  || stack[top] <= min_stack[min_top]){
            min_top++;
            min_stack[min_top] = stack[top];

        } 
        
        
    }
    
    public void pop() {
             

        if( stack[top] == min_stack[min_top] ){
           min_top--;
        }

        top--;
    }
    
    public int top() {

        if(top == -1){
          throw new RuntimeException("Stack is empty");
        }
        return stack[top];
    }
    
    public int getMin() {
        if(min_top == -1){
            throw new RuntimeException("Stack is empty");
        }
        return min_stack[min_top];
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */