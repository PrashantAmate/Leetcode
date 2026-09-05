class Solution {
    public boolean isCousins(TreeNode root, int x, int y) {
        Queue<TreeNode>q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int n = q.size();
            boolean a = false,b = false;
            for (int i=0;i<n; i++) {
                TreeNode t = q.poll();

                if(t.val==x)a = true;
                if(t.val== y)b = true;

                if(t.left!= null && t.right!= null &&((t.left.val== x &&t.right.val == y) ||
                    (t.left.val== y && t.right.val== x)))
                    return false;

                if(t.left != null) q.offer(t.left);
                if(t.right != null) q.offer(t.right);
            } if(a && b) return true;
            if(a || b) return false;
        }return false;
    }
}