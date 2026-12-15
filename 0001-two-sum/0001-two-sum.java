class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer , Integer> map = new HashMap<>();
        int [] res = { -1 , -1};
        for(int i = 0;i<nums.length;i++){
       
          int val = target - nums[i];
             if(map.containsKey(val)) {
                res[0] = map.get(val);
                res[1] = i;
                return res;
            } map.put(nums[i], i );
        }return res;
    }
}