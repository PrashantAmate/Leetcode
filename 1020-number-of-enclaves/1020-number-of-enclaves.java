class Solution {
    public int numEnclaves(int[][] grid) {
        int [][]g = grid;
         int m = g.length, n = g[0].length;
        for(int i = 0;i<m;i++) {
            dfs(g, i, 0);
            dfs(g, i, n - 1);
        }
        for(int j = 0;j <n;j++) {
            dfs(g,0, j);
            dfs(g, m- 1,j);
        }
        int c = 0;
        for(int[] r : g)
            for(int x : r)
            if(x == 1) c++;
        return c;
    }
    void dfs(int[][] g, int i, int j) {
        if(i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] == 0) return;
        g[i][j] = 0;
        dfs(g, i + 1,j);
        dfs(g, i - 1,j);
        dfs(g, i, j+ 1);
        dfs(g, i, j - 1);
    }
}