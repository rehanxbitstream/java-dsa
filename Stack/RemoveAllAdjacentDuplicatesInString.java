public class RemoveAllAdjacentDuplicatesInString{
   public String removeDuplicates(String s) {

        ArrayDeque<Character> stack = new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

        if(stack.isEmpty() || stack.peek()!=ch){
            stack.push(ch);
        }
        else{
            stack.pop();
        }


        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            
            sb.append(stack.pop());

        }
        return new String(sb.reverse());
    }
}
