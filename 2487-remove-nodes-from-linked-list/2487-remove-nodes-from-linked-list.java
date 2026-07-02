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
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> st= new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            if(st.size()==0)
            st.push(temp);
            else{
                if(temp.val<st.peek().val)
                st.push(temp);
                else{
                    while(st.size()>0 && temp.val>st.peek().val )
                    st.pop();
                    st.push(temp);
                }
            }
            temp=temp.next;
        }
        temp=st.pop();
        while(st.size()>0){
            ListNode t=st.pop();
            t.next=temp;
            temp=t;
        }
        return temp;
    }
}