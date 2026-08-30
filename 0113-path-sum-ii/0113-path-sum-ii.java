class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(root, targetSum, path, ans);
        return ans;
    }

    private void dfs(TreeNode node,int sum,List<Integer>path,List<List<Integer>> ans) {
        if (node == null) return;

        path.add(node.val);
        if (node.left == null && node.right == null && sum == node.val) {
            ans.add(new ArrayList<>(path)); 
        } else {
            dfs(node.left, sum - node.val, path, ans);
            dfs(node.right,sum- node.val, path, ans);
        } 
        path.remove(path.size()- 1);
    }
}