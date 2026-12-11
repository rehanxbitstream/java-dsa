public class EvaluateReversePolishNotation{
 Stack<Integer> stack = new Stack<>();

        for(int i=0;i<tokens.length;i++){

            if(tokens[i].equals("+")){
                int top = stack.pop();
                int second = stack.pop();
                stack.push(top+second);

            }
            else if(tokens[i].equals("-")){
                int top = stack.pop();
                int second = stack.pop();
                stack.push(second-top);

            }
            else if(tokens[i].equals("*")){
                int top = stack.pop();
                int second = stack.pop();
                stack.push(top*second);

            }
            else if(tokens[i].equals("/")){
                int top = stack.pop();
                int second = stack.pop();
                stack.push(second/top);

            }
            else{
                stack.push(Integer.parseInt(tokens[i]));
            }
            
        }
        return stack.pop();
       
        }
}
