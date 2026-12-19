public class MinStack {

    private static class Node {
        int data;
        Node next;
        int minSoFar;

        Node(int data, int minSoFar, Node next) {
            this.data = data;
            this.minSoFar = minSoFar;
            this.next = next;
        }
    }

    private Node top;
    private int size;

    public MinStack(){
        this.top = null;
        this.size = 0;
    }

    public void push(int value) {

        if(isEmpty()){
           top = new Node(value,value,null);
        }
        else{
            int currentMin = Math.min(value, top.minSoFar);
            top = new Node(value, currentMin, top);

        }
        size++;      
    }
    
    public void pop() {
        if(isEmpty()){
            return;
        }
        
        int poppedValue = top.data;
        top = top.next;
        size--;
        
        
    }
    
    public int top() {
        if(isEmpty()){
            return 0;
        }

        return top.data;

        
    }
    public boolean isEmpty(){

        return top == null;
    }
    
    public int getMin() {
        if(isEmpty()){
            return 0;
        }

        return top.minSoFar;
        
    }
}

