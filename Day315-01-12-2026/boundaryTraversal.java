//Wrong implimentation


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
        ArrayList<Integer> leafnode = new ArrayList<>();
        
        
        Queue<Node> q = new ArrayDeque<>();
        if(root!= null) {
            q.offer(root);
            left.add(root.data);
        }
        
        boolean r = true;
        while(!q.isEmpty()){
            
            int size = q.size();
            
            for(int i = 0 ; i<  size ; i++){
                
                Node node = q.poll();
                if(!r){
                    
                    if(leaf(node)){
                        leafnode.add(node.data);
                    }else if(i==0){
                        left.add(node.data);
                    }else if(i== size-1){
                        right.add(node.data);
                    }
                }else{
                    r = false ;
                }
                
                if(node.left!= null){
                    q.offer(node.left);
                }
                
                if(node.right!= null){
                    q.offer(node.right);
                }
            }
        }
        
        left.addAll(leafnode);
        
        Collections.reverse(right);
        
        left.addAll(right);
        
        
        return left;
        
    }
    
    
    
    
    
    
    boolean leaf(Node node){
        if(node.left == null && node.right == null){
            return true;
        }
        return false ;
    }
}
