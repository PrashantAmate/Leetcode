class Solution {
    public int minAddToMakeValid(String s) {

      int n = s.length();
      int p = 0 , add = 0;
      for(int i = 0; i<n;i++){
        if(s.charAt(i) == '('){ p++;}
        else{
            if(p >0)p--;
            else{add++;}
        }
      }return  p + add;







     /*  int n = s.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
         if (s.charAt(i) == ')' && !st.isEmpty() && st.peek() == '(') {
            st.pop();
            } else {
                st.push(s.charAt(i));
            }

        }
        return st.size();*/
    }
}