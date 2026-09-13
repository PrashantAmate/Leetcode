   class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length,ans = 0;
        for(int x =-n;x<= n; x++) {
            for(int y =-n;y <=n; y++) {
                int c = 0;

                for(int i = 0; i < n; i++) {
                    for(int j =0;j<n; j++) {
                        int ni = i +x,nj =j+ y;
                        if(ni>= 0 && ni<n && nj >= 0 && nj < n) {
                            if(img1[i][j]== 1 && img2[ni][nj] == 1) c++;
                        }
                    }
                }
                ans = Math.max(ans, c);
            }
        } return ans;
    }
}
