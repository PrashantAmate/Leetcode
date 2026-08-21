
class Solution {
     int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
      
       cal(root) ;
       return diameter ;
    }
    private int cal(TreeNode root){
        if(root == null) return 0 ;

        int lH = cal(root.left);
        int rH = cal(root.right);
     diameter = Math.max(diameter, lH + rH);
        return  1+ Math.max( lH , rH);
    }
}