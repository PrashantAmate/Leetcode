class Solution {
    public int smallestRangeI(int[] nums, int k) {
        int min = nums[0], max = nums[0];
        for (int x : nums) {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        int diff = max - min;
        if (diff <= 2 * k) return 0;
        return diff - 2 * k;
    }}