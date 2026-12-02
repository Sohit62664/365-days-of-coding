/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */

class Pair {
  Node node;

  int id;

  Pair(Node node, int id) {
    this.node = node;
    this.id = id;
  }
}

class Solution {

  public ArrayList<Integer> topView(Node root) {
    // code here
    // HashMap<Integer,Integer> map = new TreeMap<>();
    Map<Integer, Integer> map = new TreeMap<>();
    ArrayList<Integer> ans = new ArrayList<>();

    Queue<Pair> q = new ArrayDeque<>();
    if (root == null)
      return ans;

    q.offer(new Pair(root , 0));

    while (!q.isEmpty()) {
      Pair p = q.poll();
      if (!map.containsKey(p.id))
        map.put(p.id, p.node.data);
        
        if(p.node.left != null){
            q.offer(new Pair(p.node.left , p.id-1));
        }
        
        if(p.node.right!= null){
            q.offer(new Pair(p.node.right , p.id + 1));
        }
    }
    
    for(int key : map.keySet()){
        ans.add(map.get(key));
    }
    
    
    return ans;
    
  }
}
