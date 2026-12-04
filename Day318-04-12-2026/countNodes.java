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
    
    public int countNodes(TreeNode root) {
        if(root == null) return 0 ;
        
        int left = countNodes(root.left);
        int right = countNodes(root.right);

        return left+ right + 1;
    }
}



//Optimize code 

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
    public int countNodes(TreeNode root) {
        if(root == null) return 0 ;

        int n = 0 ;
        TreeNode temp1 = root;
        while(temp1!= null ){
            n++;
            temp1= temp1.left;
        }

        int m = 0 ;
        TreeNode temp2 = root;
        while(temp2!= null){
            m++;
            temp2= temp2.right;
        }

        if(n== m){
            return (1 << n)-1 ;
        }else{
            int left = countNodes(root.left);
            int right = countNodes(root.right);
            return 1 + left+right;
        }
    }
}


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
    public int countNodes(TreeNode root) {
        if(root == null) return 0 ;

        int n = 0 ;
        TreeNode temp1 = root;
        int m = 0 ;
        TreeNode temp2 = root;
        while(temp1!= null && temp2!= null){
            n++;
            temp1= temp1.left;
             m++;
            temp2= temp2.right;
        }

        if(temp1!= null) n++;

        if( n == m ){
            return (1 << n)-1 ;
        }else{
            int left = countNodes(root.left);
            int right = countNodes(root.right);
            return 1 + left+right;
        }
    }
}
