class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length, count = 0;
        int[][] d = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int i = 0; i < m; i++) {
         for (int j = 0; j < n; j++) {
               if (grid[i][j] == '1') {
                  count++;
            java.util.Queue<int[]> q = new java.util.LinkedList<>();
                    q.offer(new int[]{i, j});
                    grid[i][j] = '0';

                    while (!q.isEmpty()) {
                     int[] cur = q.poll();
                        for (int[] dir : d) {
                            int r = cur[0] + dir[0], c = cur[1] + dir[1];
                            if (r>=0 && c>=0 && r<m && c<n && grid[r][c]=='1') {
                                q.offer(new int[]{r, c});
                                grid[r][c] = '0';
                }
                  }
                 }
        }
     }
        } return count;
    }
}