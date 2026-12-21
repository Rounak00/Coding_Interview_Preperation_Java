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
// 1. if a leaf node simple delete
// 2. if node that have only one left child , simple attach child to its parent
// 3. if a parent node then need to find its smallest child in parent's right node, and then place it in parent's position
//     - we can either pick closest smaller or closest greater value, it's on you

// We will use Strivers Delete node code in future Tree series advance DSA

