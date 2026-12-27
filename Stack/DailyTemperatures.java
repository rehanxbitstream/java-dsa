public class DailyTemperatures{
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int []res = new int[n];


        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0;i<n;i++){
            

            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
                int prevDay = st.pop();
                res[prevDay]=i-prevDay;

            }
            st.push(i);


        }

        return res;


    }
}

        // for(int i=0;i<n;i++){
        //     for(int j = i+1;j<n;j++){
        //     if(temperatures[j]>temperatures[i]){
        //         res[i]=j-i;
        //         break;
                

        //     }
            
        //     }
        // }

        // return res;

        
