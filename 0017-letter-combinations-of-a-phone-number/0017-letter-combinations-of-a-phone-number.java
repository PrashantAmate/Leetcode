class Solution {
      List<String> list = new ArrayList<>();
     String[]map ={"", "","abc", "def","ghi", "jkl","mno", "pqrs", "tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
      if(digits.length()== 0) return list;
      backT(0 , "", digits);
      return list;    
    }
    void backT(int i , String cur , String digits){
          if(i ==digits.length()) {
            list.add(cur);
            return;
            }

        String s = map[digits.charAt(i) -'0'];
        for(int j =0;j<s.length();j++) {
            backT(i+ 1,cur +s.charAt(j),digits);
        }
    }
}