public class CheckSortedStack{

  public boolean isSorted(Stack<Integer> st){
    if(st.size()<=1){
      return true;
    }

    int prevTop = st.pop();
    int currTop = st.peek();
    
    boolean res = (prevTop<=currTop);

    
    boolean recursionRes = isSorted(st);

    //Inserting prev top element again
    st.push(prevTop);

    boolean finalResult = res && recurstionRes;

    return finalAns;
  }
  


  
}
