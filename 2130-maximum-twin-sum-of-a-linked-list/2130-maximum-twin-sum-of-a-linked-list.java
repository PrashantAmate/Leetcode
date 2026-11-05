/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ArrayList<Integer> l = new ArrayList<>();
        ListNode temp = head;
        while(temp!= null){
            l.add(temp.val);
            temp = temp.next;
            }
            int max = 0;
            int i = 0 , j = l.size() -1;
            while(i<j){
               max = Math.max(max,  l.get(i)+l.get(j));
               i++;
                j--;
            }return max ;
        }
    }
