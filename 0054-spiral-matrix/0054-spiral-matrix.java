class Solution {
    public List<Integer> spiralOrder(int[][] mat){
        ArrayList<Integer> ans = new ArrayList<>();
        int m = mat.length  , n = mat[0].length;
        int srow = 0  , scol = 0 , erow = m-1 , ecol = n-1;
      while(srow<= erow && scol <= ecol){
        for(int i = scol;i<= ecol;i++){
            ans.add(mat[srow][i]);
        }
        for(int j =srow +1 ; j<= erow; j++){
            ans.add(mat[j][ecol]);
        }
         for(int i = ecol-1; i >=scol;i--){
            if(srow == erow) break ; 
            ans.add(mat[erow][i]);
         }
        for(int j = erow -1;j>srow ;j--){
        if(scol == ecol) break;
        ans.add(mat[j][scol]);
        }
        srow++ ;scol++ ;
        erow-- ; ecol --;
        
    }return ans;
    }
}