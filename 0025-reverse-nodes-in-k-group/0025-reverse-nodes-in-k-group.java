class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        int count = 0;
        while(temp != null && count<k){
            temp = temp.next;
            count++;
        }
        if(count == k){
            ListNode curr = reverseKGroup(temp, k);

            while(count-- > 0){
                ListNode next = head.next;
                head.next = curr;
                curr = head;
                head = next;
            }

            head = curr;
        }  return head;
    }
}