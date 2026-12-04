class Solution {
    public int firstMatchingIndex(String s) {
       int n = s.length();
       int i = 0  , k = n-1;
       while(i<= k){
        if(s.charAt(i)== s.charAt(k)) return i;
        i++;k--;
       } return -1;
    }
}