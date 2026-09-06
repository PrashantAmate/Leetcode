class Solution {
    public int numDistinct(String s, String t) {
         return dfs(0,0,s, t,new HashMap<>());
    }
    private int dfs(int i,int j,String s,String t,Map<String,Integer> dp) {
        if(j ==t.length()) return 1;
        if(i== s.length()) return 0;

        String key = i +","+j;
        if(dp.containsKey(key)) return dp.get(key);
        int ans;
        if(s.charAt(i)==t.charAt(j)){
            ans = dfs(i+1,j+1,s,t,dp) +dfs(i+1, j,s,t, dp);
        } else{
            ans = dfs(i+1,j,s, t, dp);
        }
        dp.put(key, ans);
        return ans;
    }
}