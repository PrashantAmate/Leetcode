class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int j = 0;
        while(j<n){
            sum+= nums[j]; j++;
        } 
        long ls = 0;
        long rs = 0;

        long result  = Long.MAX_VALUE;
        int idx = -1;

        for(int i = 0; i<n;i++){
            ls += nums[i];
            rs = sum -ls;

            int n1 = i+1;
            int n2 = n-n1;

            long leftavg = ls/n1;
            long rightavg = (i ==n -1) ? 0 : rs/n2;

            long diff  = Math.abs(leftavg - rightavg);
            if(result > diff){
                result = diff ;
                idx = i;
            }

        } return idx;
    }
}