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
    public ListNode getKthNode(ListNode temp , int k){
        int i=1;
        while(temp!=null && i!=k){
            temp=temp.next;
            i++;
        }
        return temp;
    } 
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode temp=head;
      while(temp!=null){
        ListNode front=temp.next;
        temp.next=prev;
        prev=temp;
        temp=front;
      }
      return prev;
    }
    public ListNode swapPairs(ListNode head) {
        ListNode temp=head;
        ListNode nextNode=null;
        ListNode prevNode=null;
        while(temp != null){
        ListNode kthNode=getKthNode(temp,2);
        if(kthNode == null){
            if(prevNode != null) prevNode.next=temp;
            break;
        }
        nextNode = kthNode.next;
        kthNode.next=null;
        reverse(temp);
         if(temp==head){
            head=kthNode;
         }else{
            prevNode.next=kthNode;
         }
         prevNode=temp;
         temp=nextNode;
         }
         return head;
    }

}