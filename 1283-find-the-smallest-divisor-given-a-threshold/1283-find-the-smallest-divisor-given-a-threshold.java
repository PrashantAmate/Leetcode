class Solution {
    public int findSum(int mid, int[] nums){
        int sum = 0;
        for(int it : nums){
            sum += Math.ceil((double) it/mid);
        }  return sum;
    }
 public int smallestDivisor(int[] nums, int threshold) {
        int maximum = 0;
        for(int i : nums){
            maximum = Math.max(maximum, i);
        }
        int left = 1, right = maximum, sum = 0, divisor = maximum;
        while(left <= right){
            int mid = left + (right -left)/2;
            sum = findSum(mid, nums);
            if(sum <= threshold){
                divisor = mid;
                right = mid - 1;
            } else{
                left = mid + 1;
            }
        }  return divisor;
    }
}