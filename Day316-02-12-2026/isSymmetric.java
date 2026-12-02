/* Structure of binary tree node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
*/

class Solution {
  public boolean isSymmetric(Node root) {
    // code here
    if (root == null)
      return true;
    

    return f(root.left, root.right);
  }

  boolean f(Node leftRoot, Node rightRoot) {

    if (leftRoot == null && rightRoot == null)
      return true;

    if (leftRoot == null && rightRoot != null)
      return false;
    if (leftRoot != null && rightRoot == null)
      return false;

    if (leftRoot.data != rightRoot.data)
      return false;
      
      boolean left = f(leftRoot.left , rightRoot.right );
      
      boolean right = f(leftRoot.right , rightRoot.left);
      
      return left && right ;
          
      
  }
}
