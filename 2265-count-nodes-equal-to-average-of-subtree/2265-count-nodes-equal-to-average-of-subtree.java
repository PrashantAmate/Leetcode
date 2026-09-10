
class Solution {
    int ans = 0;
    public int averageOfSubtree(TreeNode root) {
        dfs(root);
        return ans;
    }
    void dfs(TreeNode root){
        if(root == null) return;
        if(sum(root)/ size(root) == root.val) ans++;

        dfs(root.left);
        dfs(root.right);
    }
    int size(TreeNode root){
        return (root == null) ? 0 : 1 + size(root.left) + size(root.right);
    }
    int sum(TreeNode root){
        return (root == null) ? 0 : root.val + sum(root.left) + sum(root.right);
    }
}