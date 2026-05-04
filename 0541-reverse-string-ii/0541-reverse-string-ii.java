class Solution {
    public String reverseStr(String s, int k) {
        
        char[]arr= s.toCharArray();
        int n = arr.length;
        for(int i= 0;i<n;i+=2*k){
            int j=Math.min(n-1,i+k-1);

            int l = i , r= j;

            while(l<r){
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }
        }return new String (arr);
    }
}