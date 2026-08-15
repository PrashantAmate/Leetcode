class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
          Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, 0, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int[] a, int i, List<Integer> l, List<List<Integer>> ans) {
        ans.add(new ArrayList<>(l));
        for (int j= i;j<a.length; j++) {
            if (j>i && a[j] ==a[j-1]) continue;
            l.add(a[j]);
            solve(a, j+1,l,ans);
            l.remove(l.size()-1);
        }
    }
}