class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n= nums1.length;
       Map<Integer, Integer> map = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();
        for (int num : nums2) {
            while (!st.isEmpty() && st.peek() < num) {
                map.put(st.pop(), num);
            }
            st.push(num);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
         ans[i] = map.getOrDefault(nums1[i], -1);
        }

        return ans;
}}