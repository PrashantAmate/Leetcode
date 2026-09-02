class Solution {
    public int numMatchingSubseq(String s, String[] words) {
           List<Queue<String>> buckets = new ArrayList<>();
        for(int i= 0;i< 26;i++) buckets.add(new LinkedList<>());

        for(String w :words)
            buckets.get(w.charAt(0)- 'a').offer(w);

        int count = 0;
        for(char c:s.toCharArray()) {
            Queue<String>q= buckets.get(c - 'a');
            int size = q.size();
            while(size-- >0) {
                String w = q.poll();
                if(w.length() == 1) count++;
                else buckets.get(w.charAt(1)- 'a')
                            .offer(w.substring(1));
            }
        }
        return count;
    }
}