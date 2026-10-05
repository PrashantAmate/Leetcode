class Solution {
    public int scoreOfParentheses(String s) {
        int n = s.length();
        int a = 0 , b = 0;
        for(int i = 0;i<n ; i++){
            if(s.charAt(i) == '('){a++; }
            else{ a--;
            if(s.charAt(i -1) == '('){
                b+= 1 << a ;
            }
            }
        }return b;
    }
}