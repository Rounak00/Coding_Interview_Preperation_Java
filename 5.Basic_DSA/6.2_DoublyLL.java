// Doubly LL

class Node{
    int key;
    Node next;
    Node prev;

    Node(int x) {
        key=x;
        next=prev=null;
    }

    //Traverse easy untill null
    // insert begin simple
    // insert end simple
    // delete begin simple
    // delete end smple

    public Node reverse(Node head){
        if(head==null || head.next==null){ return head;} 
        Node prev=null; Node curr=head;
        
        while(curr!=null){
            prev=curr.prev;
            curr.prev=curr.next;
            curr.next=prev;
            curr=curr.prev;
        }
        return prev.prev;
    }
}


class Test{
    public static void main(String args[]){
        Node head=new Node(10);
        head.prev=null;

        head.next=new Node(20);
        head.next.prev=head;
        head.next.next=null;
    }
}