class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> a = new Stack<>(), b = new Stack<>();
        while(l1!= null){a.push(l1.val); l1 = l1.next;}
        while(l2!= null){b.push(l2.val);l2 = l2.next;}
        int c = 0;
        ListNode h = null;
        while(!a.isEmpty()||!b.isEmpty() ||c> 0) {
            int s = c+ (a.isEmpty()?0:a.pop())+(b.isEmpty()?0:b.pop());
            ListNode n = new ListNode(s %10);
            n.next = h;
            h = n;
            c = s / 10;
        }
        return h;
    }
}