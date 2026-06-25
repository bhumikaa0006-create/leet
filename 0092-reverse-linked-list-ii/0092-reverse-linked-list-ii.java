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
        ListNode dummy=new ListNode(-1);
        ListNode t=dummy;
        t.next=head;
        for(int i=1;i<=left-1;i++)
        t=t.next;
        ListNode t1=t;
        ListNode h2=t.next;
        
        t=dummy;
        for(int i=1;i<=right;i++)
        t=t.next;
        ListNode h3=t.next;
        ListNode t2=t;
        t1.next=null;
        t2.next=null;
        t2=reverse(h2);
        t1.next=t2;
        h2.next=h3;
        return dummy.next;
    }
     ListNode reverse(ListNode head){
        ListNode p=null;
        ListNode f=null;
        ListNode c=head;
        while(c!=null){
            f=c.next;
            c.next=p;
            
            p=c;
            c=f;
        }
        return p;
    }
}