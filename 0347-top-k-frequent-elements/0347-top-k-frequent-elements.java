class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        int n = nums.length;

        for(int i = 0; i < n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(int val : map.keySet()){
            if(list.size()< k) list.add(val);
            else {
                int min = list.get(0);
                for(int x : list){
                    if(map.get(x) < map.get(min)) min = x;
                }
                if(map.get(val) > map.get(min)){
                    list.remove(Integer.valueOf(min));
                    list.add(val);
                }
            }
        }return list.stream().mapToInt(Integer::intValue).toArray();
    }
}