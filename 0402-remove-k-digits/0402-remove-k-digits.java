class Solution {
    public String removeKdigits(String nums, int k) {
        Stack<Character> st = new Stack<>();
        int rem = k;
 
        for(char dig : nums.toCharArray()){
            while(rem > 0 && !st.isEmpty()  && st.peek() > dig){
                st.pop();
                rem--;
            } st.push (dig);
        }
     while(rem >0 && !st.isEmpty()){
            st.pop();
            rem--;
        }
        StringBuilder result = new StringBuilder();
         while(!st.isEmpty()){
            result.append(st.pop());
        }
        result.reverse();

        int start = 0;
        while(start < result.length()
                && result.charAt(start) == '0') {
            start++;
        }
        if(start == result.length())  return "0";
         return result.substring(start);
    }
}