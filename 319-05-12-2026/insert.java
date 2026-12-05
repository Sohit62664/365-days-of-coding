/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public Node insert(Node root, int key) {
        // code here
        Node curr= root;
        Node prev= root;
        
        if(root == null){
            return new Node(key);
        }
        
        while(prev!= null){
            if(prev.data == key) return root;
            if(prev.data < key){
                // got to right;
                curr = prev;
                prev = prev.right;
            }else{  
                curr = prev;
                prev = prev.left;
            }
        }
        
        
        if(curr.data> key){
            // attach to left 
            curr.left = new Node(key);
        }else{
            curr.right = new Node(key);
        }
        
        return root;
    }
}
