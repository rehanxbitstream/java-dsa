public class BackspaceStringCompare{
   public Stack<Character> buildStack(String str){
         Stack<Character> stack = new Stack<>();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='#'){
                if(!stack.isEmpty())
                    stack.pop();
                
            }
            else{
                stack.push(ch);
            }
        }
        return stack;
    }

    
    public boolean backspaceCompare(String s, String t) {

        Stack s1 = buildStack(s);
        Stack s2 = buildStack(t);
        return s1.equals(s2);
        
    }
}
