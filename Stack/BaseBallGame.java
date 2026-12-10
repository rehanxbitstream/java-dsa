public class BaseBallGame{
   public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();

        for(String str :operations){
            if(str.equals("C")){
                stack.pop();

            }
            else if(str.equals("D")){
                int top = stack.peek();
                stack.push(top*2);
            }
            else if(str.equals("+")){
                int top = stack.pop();
                int nextTop = stack.peek();
                int sum = top+nextTop;
                 stack.push(top);
                stack.push(sum);
               
            }
            else{
                int i = Integer.parseInt(str);
                stack.push(i);
            }
        }
        int sum = 0;
        while(!stack.isEmpty()){
            int val = stack.pop();
            sum = sum+val;

        }
        return sum;
        
    }
}
