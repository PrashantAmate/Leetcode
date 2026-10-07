class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n ==0) return 0;
        int longest = 1;
        HashSet<Integer> st = new HashSet<>();
        for(int i = 0;i <n;i++)
            st.add(nums[i]);
        for(int x : st){
            if(!st.contains(x -1)){
                int cnt = 1;
                int y = x;
                while(st.contains(y + 1)){
                    y++; cnt++;
                } longest = Math.max(longest, cnt);
            }
        }  return longest;
    }
}