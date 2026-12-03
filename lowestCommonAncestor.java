/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    ArrayList<TreeNode> p_path;
    ArrayList<TreeNode> q_path;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ArrayList<TreeNode> ls = new ArrayList<>();
        f(root,  p,q,  ls);
       
        int ind = 0 ;
        TreeNode ans = null ;
        for (int i = 0; i < p_path.size() && i < q_path.size(); i++) {
            
            if(p_path.get(i)== q_path.get(i)) {
                // System.out.println("Hii");
                ans = p_path.get(i);
            }else{
                break ;
            }
        }
        return ans;
    }

    void f(TreeNode root, TreeNode p, TreeNode q, ArrayList<TreeNode> path) {
        if (root == null)
            return;
        path.add(root);

        if (root == p) {
            p_path = new ArrayList<>(path);
        }
        if (root == q) {
            q_path = new ArrayList<>(path);
        }

        f(root.left, p, q, path);
        f(root.right, p, q, path);
        path.remove(path.size() - 1);
    }
}
