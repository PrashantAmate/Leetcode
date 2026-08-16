class Solution {
    public List<List<String>> partition(String s) {
        List<List< String>>  ans  = new ArrayList<>();
        part(ans , new ArrayList<>(), s , 0);
        return ans;
    }
    private void part (List<List<String>> ans , List<String> temp ,String s ,int start ){
        if(start == s.length()){
            ans.add(new ArrayList<>(temp));
            return ; 
        }
        for(int i = start; i<s.length(); i++){
            if(isPalindrome(s , start , i)) {
            temp.add(s.substring(start , i +1));
            part(ans  , temp , s , i+1);
            temp.remove(temp.size()-1);
        }
    }
}
private boolean isPalindrome(String s , int left , int right){
    while (left < right ){
        if(s.charAt(left)!= s.charAt(right)) return false ;
            left++;
            right--;
        }
        return true ; 

    }
}










