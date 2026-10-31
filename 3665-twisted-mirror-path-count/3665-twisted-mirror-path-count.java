class Solution {
    public int MOD = 1_000_000_007;
    public int rec(int grid [] [], int r, int c, int d, int dp [] [] []) {
        if (r >= grid.length || c >= grid[0].length) {
            return 0;
        }
        if (r == grid.length-1 && c == grid[0].length-1){
            return 1;
        }
        if (dp[r][c][d] != -1) {
            return dp[r][c][d];
        }
        int t = 0;
        if (grid[r][c] == 0){
            t = rec(grid,r+ 1, c, 0, dp) + rec(grid, r, c + 1, 1, dp);
        }
        else{
            if (d == 1){
                t = rec(grid, r + 1, c, 0, dp);
            }
            else{
                t = rec(grid, r, c + 1, 1, dp);
            }
        }
        dp[r][c][d] = t % MOD;
        return dp[r][c][d];
       
    }
    public int uniquePaths(int[][] grid){
        int dp [] [] [] = new int[grid.length][grid[0].length][2];
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length;j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return rec(grid, 0, 0, 0, dp);
    }
}