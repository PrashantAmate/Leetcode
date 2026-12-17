class Solution {
    public int longestArithmetic(int[] nums) {
        
        int diff = nums[1] - nums[0];
        int prev = nums[1];

        int  len = 2;
        int chng = 0;
        int  BI = -1;
        int res = 0;
        for(int i = 2; i<nums.length; i++){
            if(nums[i] - prev == diff){
                prev = nums[i];
                len++;
            }else if(chng < 1){
              BI = i;
                prev = prev + diff;
                chng++;
                len++;
            }else{
                res = Math.max(res, len);
                len = 2; chng = 0;
                prev = nums [BI];
                i =  BI;
                diff = nums[BI] - nums [BI - 1];
            } 
        }
        res = Math.max(res, len);
        len = 2;
        chng = 0;
      BI = -1;
        diff = nums[nums.length - 2] - nums[nums.length - 1];
        prev = nums[nums.length - 2];
    
        for(int i = nums.length - 3; i>=0; i--){
            if(nums[i] - prev == diff){
                prev = nums[i];
                len++;
            }else if(chng < 1){
              BI = i;
                prev = prev + diff;
                chng++;
                len++;
            }else{
                res = Math.max(res, len);
                len = 2; chng = 0;
                prev = nums  [BI];
                i =  BI;
                diff = nums  [BI] - nums [BI + 1];
            } 
        }
        res = Math.max(res, len);
        return res;       
    }
}