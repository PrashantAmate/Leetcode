class Solution {
    public boolean canAliceWin(int n) {
        int miss = 55 - n;  
        long unp = Math.round(Math.sqrt(2 *miss)); 
        return unp % 2== 1; 
    }
}