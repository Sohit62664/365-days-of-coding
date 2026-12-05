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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length-1;
        return f(inorder , postorder, 0, n , 0 , n );
    }

    TreeNode f(int [] in , int[] post  , int ii ,int ij , int ip , int jp){
        if(ii> ij || jp < ip) return null ;

        TreeNode root = new TreeNode(post[jp]);
        int ind = 0 ; 
        for(int i= ii ; i<= ij ; i++){
            if(post[jp] == in[i]){
                ind = i ;
                break;
            }
        }

        root.left = f(in , post , ii, ind-1 , ip , jp - (ij-ind) -1 );
        root.right = f(in , post , ind+1 , ij , jp - (ij-ind) , jp-1 );

        return root;
    }
}
