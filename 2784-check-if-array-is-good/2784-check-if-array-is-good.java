class Solution {
    public boolean isGood(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int a : nums) map.put(a, map.getOrDefault(a, 0) + 1);
        
        int n = nums.length;
        for(int i = 1; i < n-1; i++) {
            if(map.getOrDefault(i, 0) != 1) return false;
        }
        return map.getOrDefault(n-1, 0) == 2;
    }
}