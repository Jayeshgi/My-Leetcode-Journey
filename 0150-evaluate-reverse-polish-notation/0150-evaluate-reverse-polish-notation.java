class Solution {
    public int evalRPN(String[] tokens) {
        String expr = "*/+-";
     Stack<Integer> stack = new Stack<>();
     for(int i = 0; i<tokens.length; i++){
        String token = tokens[i];
       
        if(expr.contains(token)){
            int idx2= stack.pop();
            int idx1 = stack.pop();
            int result =0;
           switch(token){
            case "+":
            result = idx1 + idx2;
            break;

            case "-":
            result =idx1 - idx2;
            break;

            case "*":
            result = idx1 * idx2;
            break;

            case "/":
            result =idx1 / idx2;
            break;
           }

           stack.push(result);
        }
        else{
            stack.push(Integer.parseInt(token));
        }
     }  
     return stack.peek();
    }
}