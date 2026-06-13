class Solution {
    public int thirdMax(int[] nums) {
        Integer first = null, second = null, third = null;
        for (int i = 0; i < nums.length; i++) {
            if (first == null || nums[i] > first) {
                first = nums[i];
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != first) {
            if (second == null || nums[i] > second) {
                    second = nums[i];
                }
            }
        }
        if (second == null) return first;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != first && nums[i] != second) {
             if (third == null || nums[i] > third) {
                    third = nums[i];
                }  }
        }
        return (third == null) ? first : third;
    }
}