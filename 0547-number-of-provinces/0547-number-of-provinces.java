class Solution {
    public int findCircleNum(int[][] g){
        
        int n = g.length, count = 0;
        boolean[] vis = new boolean[n];
        
        for(int i= 0;i< n;i++) {
            if(!vis[i]) {
                dfs(g,vis, i);
                count++;
            }
        }
        return count;
    }
    
    void dfs(int[][] g,boolean[] vis, int i) {
        vis[i] = true;
        for(int j= 0; j< g.length; j++) {
            if(g[i][j] == 1 && !vis[j]) {
                dfs(g,vis, j);
            }
        }
    }
}