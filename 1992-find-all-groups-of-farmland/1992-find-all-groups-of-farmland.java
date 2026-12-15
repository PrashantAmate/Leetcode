class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length, m = land[0].length;
        List<int[]> res = new ArrayList<>();
        boolean[][] vist = new boolean[n][m];

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(!vist[i][j] && land[i][j] == 1){
                    int i1 = i;
                    int j1 = j;

                    while(i1+1<n && land[i1+1][j] == 1) i1++;
                    while(j1+1<m && land[i][j1+1] == 1) j1++;

                    for(int k = i;k<=i1;k++){
                        for(int u = j;u<=j1;u++){
                            vist[k][u] = true;
                        }
                    }
                           res.add(new int[]{i,j,i1,j1});
                }
            }
        } return res.toArray(new int[res.size()][]);
    }
}