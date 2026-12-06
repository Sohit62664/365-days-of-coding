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

    Stack<TreeNode> assending;
    Stack<TreeNode> dessending;
    public boolean findTarget(TreeNode root, int k) {
        assending = new Stack<>();
        dessending = new Stack<>();

        helper1(root);
        helper2(root);

            int a = next();
            int b = before();
        while(a<b){
            if(a+b == k){
                return true;
            }else if(a+b > k){
                b = before();
                
            }else{
                a = next();
            }
        }

        return false ;
    }

    void helper1(TreeNode root){
        while(root != null){
            assending.push(root);
            root= root.left;
        }
    }

    void helper2(TreeNode root){
        while(root != null){
            dessending.push(root);
            root= root.right;
        }
    }

    int next(){

        TreeNode q = assending.pop();
        if(q.right != null){
            helper1(q.right);
        }
        return q.val;
    }

    int before(){
        TreeNode q = dessending.pop();
        if(q.left!= null){
            helper2(q.left );
        }

        return q.val ;
    }
}
