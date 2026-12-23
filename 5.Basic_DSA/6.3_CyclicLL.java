//circular ll last node connected with the first node

class Node{
    int key;
    Node next;
    Node(int x){
        key=x;
        next=null;
    }

    public void traverse(Node head){
        if(head==null){ System.out.println("Linked List is empty"); }
        // if(head==null){ System.out.println(head.key); }
        else{
            // int mainHead=head;
            Node trav=head;
            do{
             System.out.println(trav.key);
            }while(trav!=head);
        }
    }

    public Node insertBegin(Node head, int x) {
        Node newNode = new Node(x);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        Node trav = head;
        while (trav.next != head) {
            trav = trav.next;
        }

        newNode.next = head;
        trav.next = newNode;
        return newNode;
    }

    public static Node insertEnd(Node head, int x){
        Node newNode = new Node(x);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        Node trav = head;
        while (trav.next != head) {
            trav = trav.next;
        }

        newNode.next = head;
        trav.next = newNode;
        return head;
    }


    public Node deleteHead(Node head, int x){
        if(head==null) { System.out.println("Empty the LL"); return head;}
        else if(head.next==head){ head=null;}
        else{
            Node trav = head;
            while (trav.next != head) {
                trav = trav.next;
            }
            head=head.next;
            trav.next=head;
        } 
        return head;
    }

    public static Node deleteKth(Node head, int k) {

        if (head == null || k <= 0) return head;
        if (k == 1) {  // Delete head node
            if (head.next == head) {
                return null;
            }
            Node trav = head;
            while (trav.next != head) {
                trav = trav.next;
            }
            trav.next = head.next;
            head = head.next;
            return head;
        }
        
        Node trav = head; // Delete kth node
        for (int i = 1; i < k - 1; i++) {
            trav = trav.next;

            if (trav.next == head) {
                return head; // Invalid position
            }
        }

        Node temp = trav.next;
        if (temp == head) return head;
        trav.next = temp.next;
        temp.next = null;
        return head;
    }
}

class Test{ 
    public static void main(string args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next=head;
    }
}