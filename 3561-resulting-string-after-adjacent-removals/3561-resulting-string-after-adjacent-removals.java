class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char a :  s.toCharArray()){
           if(!st.empty() && (Math.abs(st.peek() - a) == 1 || Math.abs(st.peek() - a) == 25)) st.pop();
            else st.push(a);
    
    }
            StringBuilder ans = new StringBuilder();
        for(char a : st) ans.append(a);
        return ans.toString();
        }
}