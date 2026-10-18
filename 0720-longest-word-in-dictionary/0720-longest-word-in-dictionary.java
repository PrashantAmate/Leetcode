class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);
        Set<String> set = new HashSet<>();
        set.add("");
        String log = "";
        for( String w : words){
            String pre = w.substring(0 , w.length() - 1);
        
        if(set.contains(pre)){
            set.add(w);
            if(w.length() > log.length()){
                log = w;
            }
        }
        }
        return log;
    }
}