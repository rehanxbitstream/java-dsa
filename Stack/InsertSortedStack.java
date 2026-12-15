public class InsertSortedStack{
public void sortedInsert (Stack<Integer> st, int x){
        
// Base case: found the right spot
        
if(st.isEmpty() || st.peek() >= x) {
            st.push(x);
            return;
        }
        
// Recursive case: pop the top, go deeper, then push it back

        
int top = st.pop();
  sortedInsert(st, x);
        st.push(top);
    }
}
  
