public class ReverseStack{
     
    public  static void insertAtBottom(Stack<Integer> stack,int value){
    if(stack.isEmpty()){
    stack.push(value);
    return;
    }

    int top = stack.peek();

    stack.pop();
    insertAtBottom(stack,value);
    stack.push(top);
    } 
    
    public void reverseStack(Stack<Integer> st) {
        
        if(st.isEmpty()){
            return;
        }
        int top = st.peek();
        st.pop();
        reverseStack(st);
        insertAtBottom(st,top);
        
        
    }
}
