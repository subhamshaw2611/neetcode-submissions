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
        if(head==null) return null;
        Node mover = head;
        while(mover!=null){
            Node temp = new Node(mover.val);
            temp.next = mover.next;
            mover.next = temp;
            mover = mover.next.next;
        }
        mover = head;
        while(mover!=null){
            mover.next.random = mover.random==null?null:mover.random.next;
            mover = mover.next.next;
        }
        mover=head.next;
        while(mover.next!=null){
            mover.next = mover.next.next;
            mover = mover.next;
        }
        return head.next;
    }
}
