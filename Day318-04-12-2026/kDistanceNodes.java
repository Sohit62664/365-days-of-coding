/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = null;
        right = null;
    }
};
*/
class Solution {
    
    HashMap<Node, Node> map ;
    public ArrayList<Integer> kDistanceNodes(Node root, int target, int k) {
        // code here
        map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        
        if(root == null) return ans;
        
        assign_parent(root , null);
        
        Node tar = finder(root , target);
        
        HashSet<Node> set = new HashSet<>();
        
        Queue<Node> q = new ArrayDeque<>();
        q.offer(tar);
        set.add(tar);
        int count = 0 ;
        while(!q.isEmpty()){
            int size = q.size();
            count++;
            for(int i=0 ; i< size ; i++){
                Node p = q.poll();
                
                
                if(p.left!= null && !set.contains(p.left)){
                    q.offer(p.left);
                    set.add(p.left);
                }
                
                if(p.right != null && !set.contains(p.right)){
                    q.offer(p.right);
                    set.add(p.right);
                }
                
                Node parent = map.get(p);
                
                if(parent != null && !set.contains(parent)){
                    q.offer(parent);
                    set.add(parent);
                }
            }
            
            if(count== k){
                break;
            }
            
        }
        
        while(!q.isEmpty()){
            ans.add(q.poll().data);
        }
        
        Collections.sort(ans);
        return ans;
    }
    
    void assign_parent(Node root , Node parent){
        if(root == null) return ;
        map.put(root , parent);
        assign_parent(root.left , root);
        assign_parent(root.right , root);
    }
    
    Node finder(Node root , int tar) {
        if(root == null || root.data == tar) return root;
        
        Node left = finder(root.left , tar);
        Node right = finder(root.right , tar);
        return left != null ? left : right;
    }
}
