class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean []vist =  new boolean[nums.length];
        permut(ans , nums , new ArrayList() , vist);
        return ans;
    }
     void permut(List<List<Integer>> ans,int[] nums,List<Integer> curr,boolean[] vist) {
       if(curr.size() == nums.length){
        ans.add(new ArrayList(curr));
        return;
       } 
       for(int i = 0;i< nums.length;i++){
        if(vist[i] == true)
        continue;
        curr.add(nums[i]);
        vist[i] = true ;
        permut(ans , nums, curr , vist);
        
        curr.remove(curr.size() - 1);
        vist[i]= false;
       }
    }
}