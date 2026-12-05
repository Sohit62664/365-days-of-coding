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
    Queue<TreeNode> q = new ArrayDeque<>();
    public void flatten(TreeNode root) {
        if(root == null) return ;
        helper(root);
        TreeNode curr = root;

        q.poll();

        while(!q.isEmpty()){
            curr.right = q.poll();
            curr.left = null;
            curr= curr.right;
            
        }
        return ;        
    }

    void helper(TreeNode root){
        if(root == null){
            return ;
        }

        q.offer(root);
        helper (root.left);
        helper(root.right);
        return ;
    }
}




//Optimized Approach

/* Binary Tree Node Structure
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = null;
        right = null;
    }
}
*/
class Solution {
    public static void flatten(Node root) {
        // code here
        
        Node temp = root;
        
        while(temp != null){
            if(temp.left != null){
                Node right = temp.right;
                
                Node temp2 = temp.left ;
                
                while(temp2.right!= null){
                    temp2 = temp2.right;
                }
                temp2.right = right;
                
                temp.right = temp.left;
                temp.left = null ;
                temp = temp.right ;
            }else{
                temp= temp.right;
            }
        }
        
        return ;
    }
}



// Search in a BST
