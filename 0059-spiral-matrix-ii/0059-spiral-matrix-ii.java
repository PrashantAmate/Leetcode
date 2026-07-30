class Solution {
    public int[][] generateMatrix(int n) {
        int[][] a = new int[n][n];
        int t = 0, b = n-1, l = 0, r = n-1, val = 1;

        while (t <= b && l <= r) {
            for (int i = l; i <= r; i++) a[t][i] = val++;
            t++;

            for (int i = t; i <= b; i++) a[i][r] = val++;
            r--;

            for (int i = r; i >= l; i--) a[b][i] = val++;
            b--;

            for (int i = b; i >= t; i--) a[i][l] = val++;
            l++;
        }
        return a;
    }
}