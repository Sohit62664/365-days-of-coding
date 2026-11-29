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
    public List<Integer> postorderTraversal(TreeNode root) {
        Stack<TreeNode> st1 = new Stack<>() ;
        
        List<Integer> ans = new ArrayList<>();
        f(root , ans );

        return ans;
    }

    void f(TreeNode root , List<Integer> ans ){
        if(root == null ) return ;

        if(root.left!= null) f(root.left , ans);
        if(root.right != null ) f(root.right , ans);

        ans.add(root.val);
    }
}
