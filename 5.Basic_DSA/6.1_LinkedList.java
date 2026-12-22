//

class Node{
    int key;
    Node next;
    Node(int i){
     key=i;
     next=null;
    }
}

class Test{
    static void traverse(Node head){
        Node tra=head;
        while(tra!=null){
            System.out.println(tra.key);
            tra=tra.next;
        }
    }
    
    static void traverseRecur(Node head){
        if(head==null)return;
        System.out.println(head.key);
        traverseRecur(head.next);
    }

    static Node searchNode(Node head, int x){ // similarly we can handle and reteurn position as well
      Node t=head;
      while (t!=null){
        if(t.key==x) return t;
        if(t==null) return null;
        t=t.next;
      }
    }


    static Node insertBegin(Node head, int x){
     Node t=new Node(x);
     t.next=head;
     head=t;
     return head;
    }

    // static Node inserEnd(int x){... start a loop, end it and then temporary store last node and there put the element}
    // static Node deleteFirst(){... head should point to its next element and the element next shoul be null }
    // static Node delereLast(){... target 2nd last element, remove its  last link and thats it}
    static Node insertGivenPos(Node head, int pos, int x) {
        Node newNode = new Node(x);

        if (pos == 1) {
            newNode.next = head;
            return newNode;
        }
        Node t = head;
        for (int i = 1; i < pos - 1 && t != null; i++) {
            t = t.next;
        }
        if (t == null) return head;
        newNode.next = t.next;
        t.next = newNode;
        return head;
    }


    static Node findMiddle(Node head){
            if (head == null) return;
            Node slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            System.out.println(slow.key);
    }


    static Node reverse(Node head) {
        Node prev = null, curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    
    public static void main(String args[]){
      Node head=new Node(10);
      head.next=new Node(20);
      head.next.next=new Node(30);
    }
}