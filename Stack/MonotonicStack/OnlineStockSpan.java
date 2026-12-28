class StockSpanner {
    private Deque<int[]> st;
    

    public StockSpanner() {
        st = new ArrayDeque<>();
        
    }
    
    public int next(int price) {
        int span = 1;

        while(!st.isEmpty() && st.peek()[0]<=price){
           span = span+ st.peek()[1];
           st.pop();
        
        }
        st.push(new int[]{price,span});
        return span;
        
    }
}
