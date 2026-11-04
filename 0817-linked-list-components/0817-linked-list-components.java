class Solution {
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> s = new HashSet<>();
        for(int x : nums){
            s.add(x);
        }
        int c = 0;
        ListNode temp = head;

        while(temp != null){
            if(s.contains(temp.val) && 
              (temp.next == null || !s.contains(temp.next.val))){
                c++;
            }
            temp = temp.next;
        }

        return c;
    }
}