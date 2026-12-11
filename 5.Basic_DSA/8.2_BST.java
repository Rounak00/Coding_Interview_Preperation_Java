// Create a Binary Search Tree

class BST{
    BST left, right;
    int key;
    BST(int ele){
        left=right=null;
        key=ele;
    }
} 


// Search in BST
boolean search(Node root, int x){
    if(root==null) return false;
    else if(root.key==x) return true;
    else if(root.key<x) return search(root.right,x);
    else return search(root.left,x);
}

// Insrt in BST
Node insert(Node root, int x){
    if(root==null) return new Node(x);

    if(root.key > x) root.left=return insert(root.left,x);
    else if (root.key < x) root.right=insert(root.right,x);
    return root;
}

// Deletion of Node