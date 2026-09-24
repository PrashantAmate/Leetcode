class Solution {
    public int smallestIndex(int[] nums) {
        for(int i = 0; i < nums.length; i++){
            int m = nums[i], s = 0;
            while(m > 0){
                s += m % 10;
                m /= 10;
            }
            if(s == i) return i;
        }
        return -1;
    }
}