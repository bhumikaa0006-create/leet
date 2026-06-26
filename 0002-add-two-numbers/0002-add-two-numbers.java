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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        int carry=0;
        ListNode r=new ListNode(-1);
        ListNode t=r;
        while(l1!=null || l2!=null || carry!=0){
            
            int s=carry;
            if(l1!=null){
               s+=l1.val;
               l1=l1.next;
            }
            if(l2!=null){
                s+=l2.val;
                l2=l2.next;
            }
            t.next=new ListNode(s%10);
            t=t.next;
            carry=s/10;
        }
        return r.next;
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