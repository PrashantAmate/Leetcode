class Solution {
    public boolean isSafe(char[][] board, int row, int col, int num){
       int n = board.length;
        for(int i = 0;i<n;i++){
            if(board[i][col]== (char)(num +'0')){
            return false ;
        }
    }
     for(int j= 0 ;j<n ; j++){
        if(board[row][j]==(char)(num+ '0')){
            return false ;
        }
    }
    int sr= 3*(row/3);
    int sc =3*(col/3);

    for(int i = sr; i<sr+3;i++){
        for(int j = sc; j< sc+3 ;j++ ){
            if(board[i][j]== (char)(num +'0')){
                return false ;
            }
            }
        }
        return true  ;
    }

    public boolean helper(char[][]board ,int row ,int col  ){
        int n = board.length ; 

    if(row ==  n){
    return true;
     }
     int nrow = 0;
     int ncol = 0;

     if(col == n- 1){
        nrow = row +1;
        ncol= 0;
     }
     else {
        nrow = row ;
        ncol = col +1;
     }

     if(board [row][col] != '.'){
        return helper(board , nrow , ncol );  
     }

     for(int i = 1; i<= 9;i++){
        if(isSafe(board , row , col , i)){
            board[row][col] = (char)(i+'0');

            if(helper(board, nrow , ncol)){  
                return true ;
            }
            board[row][col] = '.';  
        }
     } return false ; 
    }

    public void solveSudoku(char[][] board) {
     helper(board , 0 , 0);       
    }
}