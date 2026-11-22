class Solution {
    public boolean checkString(String s) {
        int a = 1 , b = 1;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)== 'b' && a ==1){
               a--;
            }
            if(a==0 && s.charAt(i)=='a') return false;
        }return true ;
    }
}