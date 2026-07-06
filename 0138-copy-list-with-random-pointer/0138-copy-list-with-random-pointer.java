/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node head2=deepcopy(head);
        merge(head,head2);
        random(head,head2);
        split(head);
        return head2;
    }
    Node deepcopy(Node head){
        Node temp1=head;
        Node head2=new Node(-1);
        Node temp2=head2;
        while(temp1!=null){
            Node t=new Node(temp1.val);
            temp2.next=t;
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return head2.next;
    }
    void merge(Node head1,Node head2){
        Node dummy=new Node(-1);
        Node temp=dummy;
        Node temp1=head1;
        Node temp2=head2;
        while(temp2!=null){
            temp.next=temp1;
            temp=temp.next;
            temp1=temp1.next;
            temp.next=temp2;
            temp=temp.next;
            temp2=temp2.next;
        }
    }
    void random(Node head1,Node head2){
        Node temp1=head1;
        Node temp2=head2;
        while(temp1!=null && temp2!=null){
            if(temp1.random==null)
            temp2.random=null;
            else
            temp2.random=temp1.random.next;
            temp1=temp1.next.next;
            if(temp2.next!=null)
            temp2=temp2.next.next;
        }
    }
    void split(Node head){
        Node dummy1=new Node(-1);
        Node temp1=dummy1;
        Node dummy2=new Node(-1);
        Node temp2=dummy2;
        Node temp=head;
        while(temp!=null){
            temp1.next=temp;
            temp=temp.next;
            temp1=temp1.next;
            temp2.next=temp;
            temp=temp.next;
            temp2=temp2.next;
        }
        temp1.next=null;

    }
}