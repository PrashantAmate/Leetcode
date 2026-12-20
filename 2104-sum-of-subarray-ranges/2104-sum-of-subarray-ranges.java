class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums, true) - sum(nums, false);
    }

    public long sum(int[] nums, boolean max){
        int n = nums.length;
        long ans = 0;
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i<= n;i++){
            while(!st.isEmpty() && (i == n ||
                (max ? nums[st.peek()] <nums[i] : nums[st.peek()] > nums[i]))){

                int mid = st.pop() ,  right = i;
                int left = st.isEmpty() ? -1 : st.peek();

                long count = (long)(mid -left) * (right - mid);
                ans += count * nums[mid];
            }st.push(i);
        } return ans;
    }
}