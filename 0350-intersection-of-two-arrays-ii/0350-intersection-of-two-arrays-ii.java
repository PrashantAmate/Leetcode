class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
       Map<Integer, Integer> map = new HashMap<>();
       int a[] = nums1;
       int b[] = nums2;
        
        for(int x: a)
            map.put(x, map.getOrDefault(x, 0) + 1);
        
        List<Integer>res= new ArrayList<>();
        
        for(int x:b){
            if(map.getOrDefault(x, 0) > 0) {
                res.add(x);
                map.put(x, map.get(x)-1);
            }
        }
        
        return res.stream().mapToInt(i->i).toArray();
    }
    }
