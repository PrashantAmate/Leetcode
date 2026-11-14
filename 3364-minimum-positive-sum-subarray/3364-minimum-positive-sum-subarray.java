class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        
        List<List<Integer>> list = new ArrayList<>();


        for(int i = 0 ; i < nums.size();i++){
            for(int j = i;j<nums.size();j++){
                List<Integer> bw = new ArrayList<>();
                for(int k = i;k<= j;k++){
                    bw.add(nums.get(k));
                }
                if(bw.size()>=l&&bw.size()<=r){
                    list.add(bw);
                }
            }
        }

        int min = Integer.MAX_VALUE;

        for(int i = 0 ; i < list.size();i++){
            int sum = 0 ;
            for(int j = 0 ; j< list.get(i).size();j++){
                sum+= list.get(i).get(j);
            }
            if(sum>0){
                min = Math.min(min , sum);
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}