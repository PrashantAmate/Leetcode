class Solution {
    public int countPartitions(int[] nums) {
        int sum = 0, res = 0;
        int n =nums.length;
     for (int x : nums) sum += x;

        int left = 0;
        for (int i = 0; i < n - 1; i++) {
        left += nums[i];
        if ((left - (sum - left)) % 2 == 0) res++;
    
     } return res;
    }
}