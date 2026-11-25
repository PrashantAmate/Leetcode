class Solution {

    int magicNum = 29;
    public int smallestUniqueSubarray(int[] nums) {
        return search(nums, 1, nums.length);
    }

    private int search(int[] nums, int min, int max){
        if(min>= max){
            return min;
        }
        int mid = max - (max - min)/2;
        if(isValid(nums, mid)){
            if(mid == 1 || !isValid(nums,mid - 1)){
                return mid;
            }
            return search(nums, min, mid - 1);
        } else {
            return search(nums, mid + 1, max);
        }
    }
    private boolean isValid(int[] nums,int len){
        long val = 0;
        long tmp = 1;

        for(int i = 0;i<len;i++){
            val = val * magicNum + nums[i];
            if(i>0){
                 tmp = tmp * magicNum;
            }
        }
        Map<Long, Integer> countMap = new HashMap<>();
        countMap.put(val, 1);

        for(int i = 1;i + len - 1 <nums.length;i++){
            int endIndex = i + len-1;
            val = (val -nums[i-1]*tmp)*magicNum +nums[endIndex];
            countMap.put(val, countMap.getOrDefault(val, 0) + 1);
        }
        for(int count: countMap.values()){
            if(count == 1){
                return true;
            }
        } return false;
    }
}