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
    public boolean isPalindrome(ListNode head) {
        ListNode s=head;
        ListNode f=head;
        while(f.next!=null && f.next.next!=null){
            s=s.next;
            f=f.next.next;
        }
        ListNode head2=reverse(s.next);
        ListNode i=head;
        ListNode j=head2;
        while(j!=null){
            if(i.val!=j.val)
            return false;
            i=i.next;
            j=j.next;
        }
        return true;
    }
    ListNode reverse(ListNode head){
        ListNode p=null;
        ListNode f=null;
        ListNode c=head;
        if(head==null||head.next==null)
        return head;
        while(c!=null){
            f=c.next;
            c.next=p;
            p=c;
            c=f;
        }
        return p;
    }
}