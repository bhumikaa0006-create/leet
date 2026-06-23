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
    public ListNode oddEvenList(ListNode head) {
        ListNode o=new ListNode(-1);
        ListNode e=new ListNode(-1);
        ListNode t1=o;
        ListNode t2=e;
        ListNode t=head;
        while(t!=null ){
            t1.next=t;
            t1=t1.next;
            t=t.next;
            if(t==null)
            break;
            t2.next=t;
            t2=t2.next;
            t=t.next;
        }
        t1.next=e.next;
        t2.next=null;
        return o.next;
    }
}