class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[][] copies = new int[n][2];

        for(int i = 0;i<n;i++){
            int top = nums[i];
            int sum = 0;
            while(top != 0) {
                sum += top % 10;
                top /= 10;
            }
            copies[i][0] = sum;
            copies[i][1] = i;
        }
        Arrays.sort(copies, (a, b) ->{
            if(a[0]== b[0]){
                return Integer.compare(nums[a[1]],nums[b[1]]);
            } return Integer.compare(a[0], b[0]);
        });

        boolean[] visit = new boolean[n];
        int swaps = 0;

        for(int i = 0;i<n;i++){
            if(!visit[i]){
                int k = depth(copies, visit, i);

                if(k > 1){
                    swaps += k -1;
                }
            }
        } return swaps;
    }

    int depth(int[][] copies, boolean[] visit, int index){
        int count = 0;
        int newindex = index;

        while(!visit[newindex]){
            visit[newindex] = true;
            newindex = copies[newindex][1];
            count++;
        }  return count;
    }
}