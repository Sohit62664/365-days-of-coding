import java.util.* ;
import java.io.*; 
/*************************************************************

    Following is the Binary Tree node structure

    class BinaryTreeNode < Integer > {
        int data;
        BinaryTreeNode < Integer > left;
        BinaryTreeNode < Integer > right;

    public BinaryTreeNode(int data) {
            this.data = data;
        }
    }

*************************************************************/

public class Solution {
    public static void changeTree(BinaryTreeNode < Integer > root) {
        // Write your code here.
        f(root);
        return ;

    }

    static BinaryTreeNode<Integer> f(BinaryTreeNode < Integer > root){
        if(root == null) return root ;
        if(root.left == null && root.right == null) return root;

        int sum = 0 ;
        if(root.left != null){
            sum += root.left.data ;
        }

        if(root.right!= null){
            sum+= root.right.data;
        }

        
        if(sum > root.data){
            root.data = sum;
        }else{


            if(root.left != null){
            root.left.data = root.data ;
            }

            if(root.right!= null){
                root.right.data = root.data ;
            }
           
            
        }

        BinaryTreeNode<Integer> left = f(root.left);
        BinaryTreeNode<Integer> right = f(root.right);

        if(root.left == null && root.right == null) return root;
        root.data = 0 ;

        if(left!= null){
            root.data += left.data;
        }

        if(right!= null){
            root.data+= right.data;
        }

        return root;
        

    }
}
