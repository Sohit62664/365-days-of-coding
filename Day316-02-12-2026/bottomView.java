/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/
class Pair{
    Node node ;
    int hd ;
    Pair(Node node  , int hd){
        this.node = node ; 
        this.hd = hd;
    }
}
class Solution {
    public ArrayList<Integer> bottomView(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> map = new TreeMap<>();
        
        Queue<Pair> q = new ArrayDeque<>();
        
        if(root == null) return ans;
        
        q.offer(new Pair(root , 0 ));
        while(!q.isEmpty()){
            Pair p = q.poll();
            
            map.put(p.hd , p.node.data);
            
            if(p.node.left != null){
                q.offer(new Pair(p.node.left , p.hd-1 ) );
            }
            
            if(p.node.right != null){
                q.offer(new Pair(p.node.right , p.hd +1 ));
            }
        }
        
        for(int key : map.keySet()){
            ans.add(map.get(key));
        }
        
        return ans;
    }
}
