public class NextGreaterNodeInLinkedList{
   public int[] nextLargerNodes(ListNode head) {
        List<Integer> list = new  ArrayList<>();
        

        ListNode temp = head;

        while(temp!=null){
            list.add(temp.val);
            temp = temp.next;
        }
        int n = list.size();
        int[]arr = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0;i<n;i++){
            
            while(!st.isEmpty() && list.get(i)>list.get(st.peek())){
                int prev = st.pop();
                arr[prev] = list.get(i);
            }

            st.push(i);
        }
        return arr;

        
    }
}
