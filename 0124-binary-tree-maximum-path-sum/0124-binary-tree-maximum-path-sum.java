
class Solution {
    public int MPS(TreeNode root , int[] result){
        if(root== null) return 0;

        int left = MPS(root.left , result);
        int right  = MPS(root.right , result);

        int MStr = Math.max(Math.max(left , right )+ root.val , root.val);
        int Mcv = Math.max(MStr , left + right+root.val);

        result [0] = Math.max(result[0] , Mcv);
         
         return MStr;
    }
    public int maxPathSum(TreeNode root) {
  
       int [] result = new int [1];
        result[0] = Integer.MIN_VALUE;
          MPS(root , result );

          return result[0] ;
    }
}