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
    public boolean isValidBST(TreeNode root) {
        if (root == null)
            return true;
        if (root.left == null && root.right == null)
            return true;

        return f(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    boolean f(TreeNode root, long left, long right) {
        if (root == null)
            return true;

        if ((root.val <= left || root.val >= right)) {
            return false;
        }

        boolean ll = f(root.left, left, root.val);
        boolean rr = f(root.right, root.val, right);
        return ll && rr;

    }
}
