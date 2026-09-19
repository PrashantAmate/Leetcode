class Solution {
    public int rob(int[] nums) {
       int prevRob = 0;
        int mRob = 0;
        for(int curValue : nums) {
            int temp = Math.max(mRob,prevRob+ curValue);
            prevRob = mRob;
            mRob = temp;
        }return mRob;  
    }
}