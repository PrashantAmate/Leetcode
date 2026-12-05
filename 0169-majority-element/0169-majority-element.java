class Solution {
    public int majorityElement(int[] nums) {
        int major = nums[0] , vot = 1;
        for(int i =1 ;i<nums.length;i++){
            if(vot == 0){
                vot++;
                major = nums[i];
            }else if(major == nums[i]){
                vot++;
            }else vot--;
        }return major;
    }
}