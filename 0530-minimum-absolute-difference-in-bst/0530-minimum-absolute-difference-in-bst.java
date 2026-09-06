
class Solution {
    public int getMinimumDifference(TreeNode root) {
     Stack<TreeNode> s = new Stack<>();
        TreeNode cur = root;
        Integer prev= null;
        int min = Integer.MAX_VALUE;

        while(cur!= null ||!s.isEmpty()) {
            while(cur!= null) {
                s.push(cur);
                cur= cur.left;
            }
            cur= s.pop();
            if(prev != null)
                min = Math.min(min, cur.val- prev);

            prev = cur.val;
            cur = cur.right;
        } return min;
    }
}