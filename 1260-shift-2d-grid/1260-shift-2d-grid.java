class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
    int m = grid.length, n = grid[0].length;
    List<List<Integer>> ans = new ArrayList<>();
    for(int i=0;i<m;i++){
      ans.add(new ArrayList<>());
        for(int j=0;j<n;j++) ans.get(i).add(0);
     } 
        int tot = m*n;
    for(int i=0;i<m;i++){
         for(int j=0;j<n;j++){
         int idx = i*n + j;
     int nIdx = (idx + k) % tot;   
     int r = nIdx / n;
     int c = nIdx % n;
       
       ans.get(r).set(c, grid[i][j]);
            }
        }return ans;
    }
}