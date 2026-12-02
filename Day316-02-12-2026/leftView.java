/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/

class Pair {
  Node node;
  int level;
  Pair(Node node, int level) {
    this.node = node;
    this.level = level;
  }
}

class Solution {
  public ArrayList<Integer> leftView(Node root) {
    // code here
    ArrayList<Integer> ans = new ArrayList<>();
    Map<Integer, Integer> map = new TreeMap<>();

    Queue<Pair> q = new ArrayDeque<>();

    if (root == null)
      return ans;

    q.offer(new Pair(root, 0));
    while (!q.isEmpty()) {
      Pair p = q.poll();
      if (!map.containsKey(p.level))
        map.put(p.level, p.node.data);

      if (p.node.left != null) {
        q.offer(new Pair(p.node.left, p.level + 1));
      }
      if (p.node.right != null) {
        q.offer(new Pair(p.node.right, p.level + 1));
      }
    }
    for (int key : map.keySet()) {
      ans.add(map.get(key));
    }
    return ans;
  }
}
