class Solution {
    public int maxProfit(int k, int[] p) {
        int n = p.length;

        if (k >= n / 2) {
            int ans = 0;
            for (int i = 1; i < n; i++)
                if (p[i] > p[i - 1])
                    ans += p[i] - p[i - 1];
            return ans;
        }int[][] dp = new int[k + 1][2];

        for (int i = 0; i <= k; i++)
            dp[i][1] = Integer.MIN_VALUE;

        for (int price : p) {
            for (int i = 1; i <= k; i++) {
                dp[i][0] = Math.max(dp[i][0], dp[i][1] + price);
                dp[i][1] = Math.max(dp[i][1], dp[i - 1][0] - price);
            }
        }return dp[k][0];
    }
}