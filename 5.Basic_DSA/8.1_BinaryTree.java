class Node{
    int key; Node left, right;
    Node (int k){
        key= k;
    } 
}

class Test{
    static void inorder(Node r){
        if(r==null)return;
        inorder(r.left);
        System.out.println(r.key);
        inorder(r.right);
    }

    static void preorder(Node r){
        if(r==null)return;
        System.out.println(r.key);
        preorder(r.left);
        preorder(r.right);
    }

    static void postorder(Node r){
        if(r==null)return;
        System.out.println(r.key);
        postorder(r.left);
        postorder(r.right);
    }
    public static void main(String args[]){
        Node root=new Node(10);
        root.left=new Node(20);
        root.right=new Node(30);
        root.left.left=new Node(40);
    }
}