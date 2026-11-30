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
    int max = 0 ;
    public int diameterOfBinaryTree(TreeNode root) {
        f(root);
        // we will return max -1 the reason is we need path length not the number of nodes
        return max - 1 ;
    }

    int f(TreeNode root){
        if(root == null) return 0 ;

        int left = f(root.left);
        int right = f(root.right);

        max = Math.max(left + right +1 , max);
        return 1 + Math.max(left , right) ;
    }
}
