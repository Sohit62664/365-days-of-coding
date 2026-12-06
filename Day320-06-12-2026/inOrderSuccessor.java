/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public int inOrderSuccessor(Node root, Node k) {
        // code here
        int  successor = -1 ;
        
        while(root!= null){
            if(root.data <= k.data){
                root= root.right;
            }else{
                successor = root.data ;
                root = root.left;
            }
        }
        
        return successor;
    }
}
