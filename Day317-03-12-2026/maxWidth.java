/* Structure of a Binary Tree
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
} */

// class Pair{
//     Node node ; 
//     int ind ;
    
//     Pair(Node node , int ind ){
//         this.node = node ;
//         this.ind = ind ;
//     }
// }

class Solution {
    public int maxWidth(Node root) {
        //  code here
        Queue<Node> q = new ArrayDeque<>();
        
        if(root == null){
            return 0 ;
        }
        int max = 0;
        
        q.offer(root);
        
        while(!q.isEmpty()){
            int size = q.size();
           
            for(int i=0 ;i<  size ; i++ ){
                Node t = q.poll();
                
                if(t.left != null){
                    q.offer(t.left );
                }
                
                if(t.right != null){
                    q.offer(t.right);
                }
            }
            
            max = Math.max(max , size );
            
            
        }
        
        return max ;
    }
}
