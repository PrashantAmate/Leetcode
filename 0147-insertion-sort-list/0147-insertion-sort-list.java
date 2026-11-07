class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode temp = head;
        while(temp != null){
            ListNode next = temp.next;
            ListNode start = dummy;

            while(start.next != null && start.next.val <= temp.val){
                start = start.next;
            }
            temp.next = start.next;
            start.next = temp;
            temp = next;

        }   return dummy.next;
    }
}