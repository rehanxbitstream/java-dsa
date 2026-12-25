public class DecodeString{
public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        int num = 0;
        StringBuilder curr = new StringBuilder();

        for(char ch :s.toCharArray()){

            //Case1
            if(Character.isDigit(ch)){
                num = num*10+(ch-'0');

            }
            //Case 2 
            else if(ch=='['){
                countStack.push(num);
                stringStack.push(curr);

                num = 0;
                curr = new StringBuilder();
            }

            //Case3
            else if(ch==']'){
                int repeatCount = countStack.pop();
                StringBuilder prev = stringStack.pop();

                for(int i=1;i<=repeatCount;i++){
                    prev.append(curr);
                }
                curr = prev;


            }
            else{
                curr.append(ch);
            }
        }

        return curr.toString();


        
    }
}
