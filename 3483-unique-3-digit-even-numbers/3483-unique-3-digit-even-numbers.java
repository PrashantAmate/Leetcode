class Solution {
    public int totalNumbers(int[] digits) {
        int[]f = new int[10];
        for(int d :digits)f[d]++;
        int c = 0;
        for(int i = 100;i<=999;i++) {
            if(i %2 ==1) continue;
            int x = i;
            int[]t = new int[10];

            while(x >0){
                t[x% 10]++;
                x/= 10;
            }
            int ok = 1;
            for(int d = 0;d<10;d++) {
                if(t[d]> f[d]) {
                    ok = 0;
                    break;
                }
            } if(ok == 1)c++;
        }  return c;
    }
}