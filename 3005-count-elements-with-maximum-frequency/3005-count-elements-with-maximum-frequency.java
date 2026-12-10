class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int maxLen = 0;
        int count = 0;
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+ 1);
            maxLen = Math.max(maxLen,map.get(num));
        }        

        for(int i : map.values()){
            if(i == maxLen){
                count += i;
            }
        } return count;
    }
}