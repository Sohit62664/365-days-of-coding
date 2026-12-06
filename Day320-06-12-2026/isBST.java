/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public boolean isBST(Node root) {
        // code here
        return f(root , Long.MIN_VALUE , Long.MAX_VALUE);
    }
    
    boolean f(Node root , long min , long max){
        if(root == null) return true;
        
        if(root.data <= min || root.data >= max){
            return false ; 
        }
        
        boolean left = f(root.left , min , root.data);
        boolean right = f(root.right , root.data , max);
        
        return left && right;
    }
}
