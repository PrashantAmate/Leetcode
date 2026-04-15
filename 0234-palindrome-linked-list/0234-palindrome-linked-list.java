class Solution {
    public boolean isPalindrome(ListNode head) {
        
        int n= 0;
        ListNode temp= head;
        while(temp!= null){
            n++;
            temp= temp.next;
        }
        int arr[]=new int[n];
         temp = head;
        int i = 0;

        while (temp != null) {
            arr[i++] = temp.val;
            temp = temp.next;
        }
          int left = 0, right = n - 1;

        while (left < right) {
            if (arr[left] != arr[right]) return false;
            left++;
            right--;
        }

        return true;
    }
}
  