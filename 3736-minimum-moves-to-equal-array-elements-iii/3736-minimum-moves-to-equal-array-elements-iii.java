class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int n=nums[ nums.length-1];
        int ans = 0;
        for(int x : nums){
            if(x !=n){
                ans+= Math.abs(x-n);
            }
        }return ans;
    }
}