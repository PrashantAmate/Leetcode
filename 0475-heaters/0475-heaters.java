class Solution {
    public int findRadius(int[] houses, int[] heaters) { 
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int i = 0,dis = 0;
        for(int h : houses) {
            while(i< heaters.length - 1 &&
                  Math.abs(heaters[i+1]- h) <=Math.abs(heaters[i]- h)) {
                i++;
            }
            dis = Math.max(dis ,Math.abs(heaters[i]- h));
        }
        return dis;
        
    }
}