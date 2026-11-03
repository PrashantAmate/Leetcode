class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) return false;
        int [] fc = new int [26];
        for(char c :magazine.toCharArray()){
            fc [c-'a']++;
        }
        for(char c: ransomNote.toCharArray()){
            if(fc[c-'a']==0) return false;
            fc[c-'a']--;
        }return true;
    }
}