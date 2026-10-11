class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if((long)m*k>n) return -1;
        int left=1,right=0,ans=-1;
        
        for(int i=0;i<n;i++){
            right=Math.max(right,bloomDay[i]);
        }

        while(left<=right){
            int mid=left+(right-left)/2;
            int nb=0,c=0;
            for(int i=0;i<n;i++){
                if(bloomDay[i]<=mid){
                    c++;
                }else{
                    c=0;
                }
                if(c==k){
                    nb++;
                    c=0;  }
            } if(nb>=m){
                ans=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }  } return ans;
    }
}