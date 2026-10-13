class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0, r = 0;
        for(int i = 0;i<nums.length;i++){
            l = Math.max(l,nums[i]);
            r += nums[i];
        }
        while(l<r){
            int mid = l+(r-l)/2;
            int c = 1,sum = 0;
            for(int i = 0;i<nums.length;i++){
                if(sum+nums[i]>mid){
                    c++;
                    sum =nums[i];
                }else{
                    sum += nums[i];
                }
            } if(c>k)l= mid+1;
            else r = mid;
        } return l;
    }
}