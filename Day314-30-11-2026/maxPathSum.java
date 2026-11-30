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
    int max = Integer.MIN_VALUE;
    TreeNode actual;

    public int maxPathSum(TreeNode root) {
        f(root);
        actual = root;
        return max;
    }

    int f(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = f(root.left);
        int right = f(root.right);

        // max = Math.max(left  + root.val , Math.max(max , right + root.val) );
        max = Math.max(max , root.val +  Math.max(left, 0) +  Math.max(right , 0));
        // max = Math.max(max , root.val);
        // max = Math.max(max , Math.max(left , right));
        return root.val + Math.max(0 , Math.max(left , right));
    }
}
