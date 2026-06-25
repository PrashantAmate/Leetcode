 class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode fast =head;
        ListNode slow = head;
        for(int i=0;i<k;i++){
            fast= fast.next;
        }
        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        fast= head;
        for(int i=1;i<k;i++){
            fast = fast.next;
        }
        int temp= fast.val;
        fast.val= slow.val;
        slow.val = temp;
        return head;
        
    }
}