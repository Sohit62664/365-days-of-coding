/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;

        int lh = hight(root.left);
        int rh = hight(root.right);

        if(Math.abs(lh - rh) > 1) return false; 

        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);

        return (left && right) ; 
    }

    int hight(TreeNode root){
        if( root == null) return 0 ; 
        
        int left =  hight(root.left);
        int right  =  hight(root.right );

        return 1+  Math.max(left , right);
    }
}





//Optimize Approach without using flag 
/* Structure of binary tree node
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}*/

class Solution {
    public boolean isBalanced(Node root) {
        // code here
        
        return hight(root) == -1 ? false : true ;
        
    }
    
    int hight(Node root){
        if(root == null) return 0 ;
        
        int left = hight(root.left);
        int right = hight(root.right);
        
        if(Math.abs(right- left) > 1) return -1 ;
        
        if(left== -1 || right == -1) return -1 ; 
        
        return 1+ Math.max(left , right);
    }
}



//With flag 
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    boolean flag = true;
    public boolean isBalanced(TreeNode root) {
        hight(root);
        return flag;
    }

    int hight(TreeNode root){
        if( root == null) return 0 ; 
        
        int left =  hight(root.left);
        int right  =  hight(root.right );
        if(Math.abs(left-right) >1 ) flag = false;

        return 1+  Math.max(left , right);
    }
}
