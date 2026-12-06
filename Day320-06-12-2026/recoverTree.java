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
    public void recoverTree(TreeNode root) {
        first = null;
        second = null;
        middle = null;
        f(root);

        if(second != null){
            int temp = first.val ; 
            first.val = second.val;
            second.val = temp ;
        }else{
            int temp = first.val ; 
            first.val = middle.val;
            middle.val = temp ;
        }


        
    }

    TreeNode first;
    TreeNode second;
    TreeNode middle;
    TreeNode prev = null;
    int count = 0;

    void f(TreeNode root){
        if(root == null) return ;

        f(root.left);
        if(prev!= null){
            if(prev.val> root.val){
                //violated 
                if(count== 0){
                    first = prev ; 
                    middle = root ;
                    count ++;
                }else{
                    second = root;
                    return ;
                }
            }
        }
        prev = root;
        f(root.right);
    }
}
