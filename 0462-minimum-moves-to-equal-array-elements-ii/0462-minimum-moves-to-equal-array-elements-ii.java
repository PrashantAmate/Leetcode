class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
       
       int mid = n%2 ==0 ? (nums[n/2]+nums[n/2-1])/2 : nums[n/2];
       int steps = 0;
       for( int x : nums){
        steps += Math.abs(x - mid);
       }return  steps;

    } 
}