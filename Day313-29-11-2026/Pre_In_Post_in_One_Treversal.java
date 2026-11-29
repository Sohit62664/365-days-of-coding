
/*
Output :
Preorder: [1, 2, 4, 6, 3, 5, 7]
Inorder: [4, 2, 6, 1, 5, 3, 7]
Postorder: [4, 6, 2, 5, 7, 3, 1]

The Tree is 
          1
        /   \
       2     3
      / \   / \
     4   6 5   7

*/






import java.util.ArrayList;
import java.util.Stack;




class TreeNode {
    int data ;
    TreeNode left ;
    TreeNode  right;

    TreeNode(int data){
        this.data = data ;
        this.left = null;
        this.right = null ;
    }
    
}


class Pair{
    TreeNode node ;
    int num ;

    Pair(TreeNode node , int num){
        this.node = node ; 
        this.num = num ;
    }
}

public class pre_in_post {

    static void treverse(TreeNode root){
        ArrayList<Integer> pre = new ArrayList<>();
        ArrayList<Integer> in = new ArrayList<>();
        ArrayList<Integer> post = new ArrayList<>();
        
        if(root == null) return;
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(root , 1)) ;


        while(!st.isEmpty()){
            Pair it = st.pop();
            if(it.num == 1){
                pre.add(it.node.data);
                it.num++;
                st.push(it);

                if(it.node.left != null){
                    st.push(new Pair(it.node.left , 1));
                }
            }else if(it.num ==  2){
                in.add(it.node.data);
                it.num++;
                st.push(it);

                if(it.node.right!= null){
                    st.push(new Pair(it.node.right , 1));
                }
            }else{
                post.add(it.node.data);
            }
        }

        System.out.println("Preorder: " +  pre);
        System.out.println("Inorder: " + in);
        System.out.println( "Postorder: " +post);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new  TreeNode(4);
        root.left.right = new  TreeNode(6);

        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);
        
        treverse(root);
    }
}




