/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        ArrayList<Integer> leafnodes = new ArrayList<>();
        
        if(root == null) return left;
        
        
        if(root.left == null && root.right== null){
            return new ArrayList<Integer>(Arrays.asList(root.data));
        }
        
        
        Queue<Node> q = new ArrayDeque<>();
        if(root!= null) {
            // q.offer(root);
            left.add(root.data);
        }
        
        rightnodes(root.right , right);
        
        leftnodes(root.left , left);
        
        
        leafs(root , leafnodes);
        left.addAll(leafnodes);
        
        Collections.reverse(right);
        
        left.addAll(right);
        
        
        return left;
        
    }
    
    
    void leafs(Node root , ArrayList<Integer> leafnodes){
        if(root == null) return ;
        
        if(leaf(root)){
            leafnodes.add(root.data);
        }
        
        leafs(root.left, leafnodes);
        leafs(root.right, leafnodes);
    }
    
    void leftnodes(Node root, ArrayList<Integer> left){
        if(root == null ) return ;
        
        if(leaf(root)) return ;
        
        if(root.left != null){
            left.add(root.data);
            leftnodes(root.left , left);
        }else{
            left.add(root.data);
            leftnodes(root.right , left);
        }
    }
    
    
    void rightnodes(Node root , ArrayList<Integer> right){
        
        if(root == null) return;
        
        if(leaf(root)) return ;
        
        if(root.right!= null){
            right.add(root.data);
            rightnodes(root.right , right);
        }else{
            right.add(root.data);
            leftnodes(root.left , right);
        }
    }
    
    
    
    
    
    
    
    boolean leaf(Node node){
        if(node.left == null && node.right == null){
            return true;
        }
        return false ;
    }
}
