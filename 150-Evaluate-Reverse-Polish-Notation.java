class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> stack = new Stack<>();

        for(String tok : tokens){
            if(tok.equals("+")){
                int b = stack.pop();
                int a = stack.pop();

                stack.push(a+b);
            }else if(tok.equals("-")){
                int b = stack.pop();
                int a = stack.pop();

                stack.push(a-b);
            }else if(tok.equals("*")){
                int b = stack.pop();
                int a = stack.pop();

                stack.push(a*b);
            }
            else if(tok.equals("/")){
                int b = stack.pop();
                int a = stack.pop();

                stack.push(a /b);
            } else {
                stack.push(Integer.parseInt(tok));
            }
        }
        return stack.pop();
    }
}