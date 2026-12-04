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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length-1;

        return f(preorder , inorder , 0 , n , 0 , n);
    }

    TreeNode f(int[] pre , int[] in , int ii , int ij , int ip ,int  jp){
        if(ii > ij || ip> jp) return null ;

        TreeNode root = new TreeNode(pre[ip]); 
        int ind = 0 ; 
        for(int i = ii ; i<= ij ; i++ ){
            if(pre[ip] == in[i]){
                ind = i  ; 
                break ;
            }
        }

        root.left = f(pre , in , ii , ind-1  , ip +1 , ip + ind - ii);
        root.right = f(pre ,in , ind +1 , ij , ip + ind -ii +1  , jp );

        return root ;
    }
}
