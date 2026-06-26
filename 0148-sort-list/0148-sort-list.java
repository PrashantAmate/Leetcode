class Solution {
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode slow = head;
        ListNode fast = head, prev = null;
     while(fast != null && fast.next != null){
            prev = slow;
         slow = slow.next;
          fast = fast.next.next; }
        prev.next = null;
        ListNode l1 = sortList(head);
        ListNode l2 = sortList(slow);

        return merge(l1, l2);
    }
    ListNode merge(ListNode a, ListNode b){
        ListNode d = new ListNode(-1), t = d;
        while(a != null && b != null){
      if(a.val <= b.val){
         t.next = a;
        a = a.next;
            }
             else {
                t.next = b;
                b = b.next;
            }
            t = t.next;
        }
        if(a != null) t.next = a;
        else t.next = b;
        return d.next;
    }
}