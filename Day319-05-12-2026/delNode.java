/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};
*/

class Solution {
    public Node delNode(Node root, int key) {
        // code here
        if(root == null) return null;
        Node dummy = root;
        
        if(root.data == key) return helper(root);
        while(root!= null){
            if(root.data> key){
                if(root.left != null && root.left.data== key){
                    root.left = helper(root.left);
                }else{
                    root = root.left;
                }
            }else{
                if(root.right!= null && root.right.data == key){
                    root.right = helper(root.right);
                }else{
                    root= root.right ;
                }
            }
        }
        
        return dummy;
    }
    
    Node helper(Node root){
        if(root.left == null) return root.right;
        else if(root.right == null) return root.left;
        else{
            Node rightChild = root.right;
            Node lastright= lastrightchild(root.left);
            
            lastright.right = rightChild;
            return root.left;
        }
    }
    
    Node lastrightchild(Node root){
        if(root.right== null) return root;
        return lastrightchild(root.right);
    }
}
