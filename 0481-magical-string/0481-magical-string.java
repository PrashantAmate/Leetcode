class Solution {
    public int magicalString(int n) {
        if(n <=0) return 0;
        if(n <=3) return 1;

        int[] s = new int[n + 2];
        s[0]= 1;  s[1] = 2;  s[2] = 2;
        int c = 1, i = 2, num = 1,index = 3;    
        while(index <n){
            int repeat = s[i];
            for(int j = 0;j<repeat && index<n;j++){
                s[index] = num;
                if(num == 1) c++;
                index++;
            }
            num = (num == 1)? 2 : 1;
            i++;
        }  return c;
    }
}