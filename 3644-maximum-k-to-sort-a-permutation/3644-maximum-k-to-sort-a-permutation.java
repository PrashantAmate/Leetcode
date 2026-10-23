class Solution {
    public int sortPermutation(int[] nums) {
        int n = nums.length;
        int s = -1;
        for(int i = 0;i<n;i++){
            if(nums[i] != i)
            s &= nums[i];
        } return s == -1 ? 0 : s;
    }
}