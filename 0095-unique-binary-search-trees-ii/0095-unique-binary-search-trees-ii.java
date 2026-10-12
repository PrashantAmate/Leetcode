/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    HashMap<Integer, List<TreeNode>> dp = new HashMap<>();
    public List<TreeNode> solve(int start,int end){
        if(start>end){
            List<TreeNode> nullList = new ArrayList<>();
            nullList.add(null);
            return nullList;
        }
        if(dp.containsKey(start *10 +end)){
            return dp.get(start *10 + end);
        }
        if(start == end){
            List<TreeNode> singleNodeList = new ArrayList<>();
            singleNodeList.add(new TreeNode(start));
            return singleNodeList;
        }
        List<TreeNode> result = new ArrayList<>();
        for(int i = start;i<= end;i++){
            List<TreeNode> leftBSTs = solve(start, i - 1);
            List<TreeNode> rightBSTs = solve(i + 1, end);
            for(TreeNode lRoot : leftBSTs){
                for(TreeNode rRoot : rightBSTs){
                    TreeNode root = new TreeNode(i);
                    root.left = lRoot;
                    root.right = rRoot;
                    result.add(root);
                }
            }
        }
        dp.put(start * 10 + end, result);
        return result;
    }
    public List<TreeNode> generateTrees(int n) {
        return solve(1, n);
    }
}
