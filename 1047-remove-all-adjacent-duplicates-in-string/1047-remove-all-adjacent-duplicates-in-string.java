class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        int i = 0;
       StringBuilder so = new StringBuilder();
        for(char ch:s.toCharArray()){
            if(stack.isEmpty() || stack.peek() != ch)
            {
                stack.push(ch);  }
            else{ stack.pop();  }   
        }
        for(char j: stack){
            so.append(j);
        }
        return so.toString();
    }
}