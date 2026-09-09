class Solution {
    public long countCommas(long n) {
    long c = 0 , k =1 ;
    long t = 1000;
    while(t <= n){
          c += (Math.min(n, t*1000- 1)-t +1)*k;
        t *= 1000; 
        k++;

    } return c ; 
    }
}