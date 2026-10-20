class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm = new HashMap<>();
        for(String s:strs){
            char ch[] = s.toCharArray();
            Arrays.sort(ch);
            String ns = new String(ch);
            if(!hm.containsKey(ns)){
                hm.put(ns,new ArrayList<String>());
            }
            hm.get(ns).add(s);
        }return new ArrayList<>(hm.values());
    }
}