class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i = 0 ,j = 0, k = 0;
        while(j<n){
            int c = 0;
            char ch = chars[j];
            while(j<n && chars[j]==ch){
                c++;
                j++;
            }
            chars[k++] = ch;
            if(c>1){
                for(char x : String.valueOf(c).toCharArray()){
                    chars[k++] = x;
                }
            }
        }  return k;
    }
}