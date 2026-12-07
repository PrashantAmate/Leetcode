
class Solution {
   
        long min = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        private void dfs(TreeNode node){
            if(node == null){
                return ;
            }
            if(node.val < min){
                min2 = min;
                min = node.val;
            }
            else if(node.val < min2 && node.val != min){
                min2 = node.val;
            }
            dfs(node.left);
            dfs(node.right);
        
        }
         public int findSecondMinimumValue(TreeNode root) {
            dfs(root);
            if(min2 == Long.MAX_VALUE){
                return -1;
            }
            else {return (int) min2;}
        
    }
}