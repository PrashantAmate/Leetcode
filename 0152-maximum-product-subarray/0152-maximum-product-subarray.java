class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int ans = nums[0];
       for(int i =0;i<n;i++){
        int c = 1;
        for(int j = i;j<n;j++){
            c *= nums[j];
            ans = Math.max( c , ans);
        }
       }return ans ;
    }
}