/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    StringBuilder sb ;
    public String serialize(TreeNode root) {
        sb = new StringBuilder();
        helper1(root);
        System.out.println(sb.toString());
        return sb.toString();
    }
    void helper1(TreeNode root){
        if(root == null ){
            sb.append("null ");
            return ;
        }

        sb.append(root.val+ " ");

        helper1(root.left);
        helper1(root.right);
        return ;
    }


    String ss [] ;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        // String s = data .toString();
        ss= data.split(" ");

        // System.out.println(Arrays.toString(ss));
        i=0;
        return helper2();

        
    }

    int i  ;
    TreeNode helper2(){
        // if(i> data.length) return null;

        if(i >= ss.length || ss[i].equals("null")){
            i++;
            return null;
        }

        int data = Integer.parseInt(ss[i++]);
        TreeNode root = new TreeNode(data);

        // System.out.println(i);

        root.left = helper2();
        root.right  = helper2();

        return root;
    }

}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
