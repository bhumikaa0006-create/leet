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
    public ListNode doubleIt(ListNode head) {
        head=reverse(head);
        ListNode t=new ListNode(-1);
        ListNode res=t;
        int carry=0;
        while(head!=null || carry!=0){
            int sum=carry;
            if(head!=null){
                sum+=2*head.val;
                head=head.next;
            }
            res.next=new ListNode(sum%10);
            res=res.next;
            carry=sum/10;
        }
        return reverse(t.next);
    }
    ListNode reverse(ListNode head){
        ListNode p= null;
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