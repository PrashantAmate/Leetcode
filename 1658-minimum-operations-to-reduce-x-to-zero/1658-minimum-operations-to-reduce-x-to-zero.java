class Solution {
    public int minOperations(int[] nums, int x) {
      
       int target = -x;
       for(int i : nums) target +=i ;
       if(target < 0) return -1;
       if(target == 0 ) return nums.length;
         HashMap<Integer ,Integer> m = new HashMap<>();
       m.put( 0 ,-1);
       int res = -1 , sum = 0;
       for(int i= 0 ; i<nums.length ;i++){
        sum += nums[i];
        if(m.containsKey(sum- target)){
            res = Math.max(res ,i - m.get(sum- target) );

        }m.put(sum ,i);
       }return res == -1 ? -1 : nums.length - res; 

    }
}