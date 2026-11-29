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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        List<List<Integer>> ans = new ArrayList<>();
        if (root != null)
            q.offer(root);
        
        while(!q.isEmpty()){
            int size= q.size() ;
            List<Integer> level = new ArrayList <>();

            for(int i =0 ; i< size ; i++ ){
                TreeNode peek = q.poll();
                if(peek.left!= null) q.offer(peek.left);
                if(peek.right!= null) q.offer(peek.right);
                level.add(peek.val);
            }

            ans.add(level);
        }

        return ans;
    }
}
