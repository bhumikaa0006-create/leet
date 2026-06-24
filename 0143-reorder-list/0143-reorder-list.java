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
    public void reorderList(ListNode head) {
        ListNode s=head;
        ListNode f=head;
        while(f!=null && f.next!=null){
            s=s.next;
            f=f.next.next;
        }
        ListNode head2=reverse(s.next);
        s.next=null;
       ListNode k=head;
        while(head2!=null){
          ListNode i=head.next;
          ListNode j=head2.next;
          head.next=head2;
          head2.next=i;
          head=i;
          head2=j;

        }
        
    }
    ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode fwd=null;
        ListNode curr=head;
        while(curr!=null){
            fwd=curr.next;
            curr.next=prev;
            prev=curr;
            curr=fwd;
        }
        return prev;
    }
}