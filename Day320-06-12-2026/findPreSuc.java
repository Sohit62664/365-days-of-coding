/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;
    Node(int x) {
        data = x;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Node> findPreSuc(Node root, int key) {
        // code here
        Node successor = null ;
        Node predecessor = null ;
        Node dummy = root;
        while(root!= null){
            if(root.data < key){
                predecessor = root;
                root= root.right;
            }else if( root.data> key) {
                successor = root ;
                root= root.left ;
            }else{
                if(root.left!= null){
                    Node temp = root.left;
                    
                    while(temp.right!= null){
                        temp = temp.right;
                    }
                    
                    predecessor = temp ;
                }
                
                if(root.right!= null){
                    Node temp = root.right;
                    while(temp.left != null){
                        temp = temp.left;
                    }
                    
                    successor= temp ;
                    
                }
                
                break;
            }
        }
        
        return new ArrayList<Node>(Arrays.asList(predecessor, successor));
        
    }
}
