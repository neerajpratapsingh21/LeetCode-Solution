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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null || left == right) return head;
        ListNode before = head;
        for(int i = 1; i < left - 1; i++){
            before = before.next;
        }
        ListNode curr;
        if(left != 1){
          curr = before.next;
        }else{
          curr = before;
        }
       
        ListNode prev = null;
        ListNode revList = curr;

        for(int i = 1; i <= right - left + 1; i++){
           ListNode front = curr.next;
           curr.next = prev;
           prev = curr;
           curr = front;
        }
      revList.next = curr;
        if(left == 1){
            return prev;
        }

        before.next = prev;
        return head;
    }
}