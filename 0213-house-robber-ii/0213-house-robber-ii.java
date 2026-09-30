class Solution {
    public int rob(int[] nums) {
        int n= nums.length;
        if(n==1) return nums[0];
        return Math.max(solve(nums, 0, n-2), solve(nums, 1, n-1));
    }
    public int solve(int[] nums, int l, int r){
        int len = r-l+1;
        int[] dp = new int[len+1];
        dp[1]=nums[l];
        int max=0;
        for(int i=2; i<=len; i++){
            int num = nums[l+i-1];
            dp[i]= Math.max((num+dp[i-2]),dp[i-1]);
        }
        return dp[len];
    }
}