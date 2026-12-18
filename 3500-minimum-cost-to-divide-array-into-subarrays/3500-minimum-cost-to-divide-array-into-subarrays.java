class Solution {
    long[] suffix_cost_sum;
    long[] prefix_nums_sum;

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        suffix_cost_sum = new long[n + 1];
        prefix_nums_sum = new long[n];

        suffix_cost_sum[n] = 0;
        suffix_cost_sum[n - 1] = cost[n - 1];

        for(int i = n - 2; i >= 0; i--)
            suffix_cost_sum[i] = cost[i] + suffix_cost_sum[i + 1];

        prefix_nums_sum[0] = nums[0];

        for (int i = 1; i < n; i++)
            prefix_nums_sum[i] = nums[i] + prefix_nums_sum[i - 1];

        long[] dp = new long[n];
        Arrays.fill(dp, -1);

        helper(0, nums, cost, k, dp);
        return dp[0];
    }

    long helper(int i, int[] nums, int[] cost, int k, long[] dp) {
        if(i == nums.length) return 0;

        if(dp[i] != -1) return dp[i];

        long min = Long.MAX_VALUE;
        long subarray_cost = 0;

        for(int x = i;x< nums.length;x++){
            subarray_cost += cost[x];

            long value = (prefix_nums_sum[x] + k) * subarray_cost;
            value += helper(x + 1, nums, cost, k, dp);
            value += k * suffix_cost_sum[x + 1];

            min = Math.min(min, value);
        } return dp[i] = min;
    }
}