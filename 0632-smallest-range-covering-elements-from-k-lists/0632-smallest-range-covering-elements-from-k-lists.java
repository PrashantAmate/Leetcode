class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
         PriorityQueue<int[]> pq = new PriorityQueue<>((x,y)->x[0]-y[0]);
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.size(); i++) {
            int v = nums.get(i).get(0);
            pq.add(new int[]{v,i,0});
            max = Math.max(max, v);
        }

        int L = 0, R = Integer.MAX_VALUE;

        while (true) {
            int[] t = pq.poll();
            int min = t[0];

            if (max - min < R - L) { L = min; R = max; }

            if (++t[2] == nums.get(t[1]).size()) break;

            t[0] = nums.get(t[1]).get(t[2]);
            pq.add(t);
            max = Math.max(max, t[0]);
        }

        return new int[]{L, R};
    }
}