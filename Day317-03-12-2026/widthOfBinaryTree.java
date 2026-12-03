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
 class Pair{
    TreeNode node ;
    int index;
    Pair(TreeNode node , int x){
        this.node = node ;
        this.index = x ;
    }
 }
class Solution {
    int max ;
    public int widthOfBinaryTree(TreeNode root) {
       Queue<Pair> q = new ArrayDeque<>();
       if(root == null){
        return 0 ; 
       }

       q.offer(new Pair(root , 1));

       while(!q.isEmpty()){
        int size = q.size();
        int left = 0; 
        int right = 0 ;
        for(int i =0 ; i< size ; i++){
            Pair temp = q.poll();
            if(i== 0){
                left = temp.index ;
            }
            if(i== size-1){
                right = temp.index;
            }
            if(temp.node.left != null) q.offer(new Pair(temp.node.left , temp.index *2 ));
            if(temp.node.right != null) q.offer(new Pair(temp.node.right , temp.index *2 +1 ));
        }
        max = Math.max(right - left + 1 , max);
       }

       return max ;
    }

    // void f(TreeNode root , )
    
}
