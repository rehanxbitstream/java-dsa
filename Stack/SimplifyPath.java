public class SimplifyPath{
  
  public String simplifyPath(String path) {
        String [] dirArr = path.split("/");
        Stack<String> stack = new Stack<>();

        for(String dirName : dirArr){

            if(dirName.equals("")|| dirName.equals(".")){
                continue;
            }
            if(dirName.equals("..")){
                if(!stack.isEmpty())
                stack.pop();
            }
            else{
                stack.push(dirName);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(String name:stack){
            sb.append("/").append(name);

        }
        if(stack.isEmpty()){
            return "/";
        }

        return sb.toString();

        
    }
  
}
