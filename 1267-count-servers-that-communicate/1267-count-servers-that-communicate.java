class Solution {
    public int countServers(int[][] grid) {
        int c = 0;
         int [] rowc = new int[grid.length];
        int []colc = new int[grid[0].length];
       
        for(int i = 0;i<grid.length;i++){
            for(int j =0;j<grid[i].length;j++){
             if(grid[i][j] == 1){
                    rowc[i]++;
                    colc[j]++;
                }
            }
        }
         for(int i = 0;i<grid.length;i++){
            for(int j =0;j<grid[i].length;j++){
                if(grid[i][j]==1 && (rowc[i] >1 || colc[j] >1)){
                    c++;
                }
            }
    }return c;
}
}