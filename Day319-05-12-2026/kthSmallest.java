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
    public int kthSmallest(TreeNode root, int k) {
        ans = -1 ;
        i = 0 ;

        f(root , k);

        return ans;
    }
    int i ; 
    int ans ;
    void f(TreeNode root , int k){
        if(root == null) return ;

        f(root.left , k );
        i++;
        if(i==k){
            ans = root.val ;
            i++;
            return  ;
        }

        f(root.right , k);
    }
}
