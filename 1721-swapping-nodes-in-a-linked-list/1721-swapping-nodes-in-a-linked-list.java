
class Solution {
    public ListNode swapNodes(ListNode head, int k) {
       ListNode  fast = head ;
       ListNode slow = head;
       for( int i =1 ;i<= k;i++){
        fast = fast.next;
       } 
       while(fast != null){
        fast = fast.next;
        slow = slow.next;
       }
       fast = head;
       for(int j = 1;j<= k -1 ;j++){
          fast = fast.next;
       }
        int  temp = fast.val;
       fast.val = slow.val ;
       slow.val = temp;
       return head;
    }
}