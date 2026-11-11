class Solution {
    public int trailingZeroes(int n) {
        int t0 = 0;
        while(n>= 5){
            n /=5;
            t0 += n;
        }return t0;
    }
}