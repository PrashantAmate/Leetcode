class Solution {
    StringBuilder  ans = new StringBuilder();
    
    int [] leader;
      int find(int x){
        if(leader[x] != x)  {
            leader[x]= find(leader[x]);
        }

     return leader[x];
        
     }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
       leader= new int [s.length()];
        for(int i = 0;i < s.length();i++){
            leader[i] = i;
        } for(List<Integer> p: pairs){
            int a= find(p.get(0));
            int b= find(p.get(1)); 
            if(a!=b) leader[a]=b;  
        }
       HashMap<Integer, PriorityQueue<Character>  >groups= new HashMap<>();
        for(int i=0;i< s.length();i++){
            int root=find(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).add(s.charAt(i));

        }
        for(int i=0;i<s.length();i++){
            ans.append(groups.get(find(i)).poll());
        }return ans.toString();

    }
    


   
}