class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
     int n = rooms.size();
     boolean vist[] = new boolean[n];
    Queue<Integer> q = new LinkedList<>();
    q.add(0);
     vist[0] = true;

    while(!q.isEmpty()){
        int front = q.remove();
        for(int ele : rooms.get(front)){
           if(!vist[ele]){
                q.add(ele);
                vist[ele] = true;
            }
        }
    }
    for(boolean flag: vist){
        if(!flag) return false;
    } return true;
    }
}