/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Node {
    int data;
    Node left;
    Node right;
    Node parent;

    Node(int data) {
        this.data = data;
    }
}

class Solution {
    List<Integer> ans;
    int nodes;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        ans = new ArrayList<>();
        if (root == null)
            return ans;

        nodes = 0;

        Node newNode = construct(root, null);
        Node newtarget = findTar(newNode, target.val);
        visited = new boolean[501];
        helper(newtarget, k, 0, newtarget.data);
        return ans;
    }

    Node findTar(Node root, int data) {
        if (root == null)
            return null;

        if (root.data == data)
            return root;

        Node left = findTar(root.left, data);
        Node right = findTar(root.right, data);

        if (left != null)
            return left;
        else
            return right;
    }

    Node construct(TreeNode root, Node parent) {
        if (root == null)
            return null;

        Node curr = new Node(root.val);
        nodes++;
        curr.parent = parent;
        curr.left = construct(root.left, curr);
        curr.right = construct(root.right, curr);

        return curr;
    }

    boolean[] visited;

    void helper(Node root, int k, int count, int tar) {
        if (root == null)
            return;

        if(k== 0) {
            ans.add(root.data) ;
            return ;
        }

        if (count == k && tar != root.data)
            ans.add(root.data);
        if (count > k)
            return;
        if (!visited[root.data]) {
            visited[root.data] = true;
            if (root.right != null && !visited[root.right.data]) {
                helper(root.right, k, count + 1, tar);

            }
            if (root.left != null && !visited[root.left.data]) {
                helper(root.left, k, count + 1, tar);

            }
            if (root.parent != null && !visited[root.parent.data]) {
                helper(root.parent, k, count + 1, tar);

            }
            
        }
        // visited[root.data] = true;

    }

}






// Approach 
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Node {
    int data;
    Node left;
    Node right;
    Node parent;

    Node(int data) {
        this.data = data;
    }
}

class Solution {
    List<Integer> ans;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        ans = new ArrayList<>();
        if (root == null)
            return ans;

        Node newNode = construct(root, null);
        Node newtarget = findTar(newNode, target.val);
        visited = new HashSet<>();
        helper(newtarget, k, 0);
        return ans;
    }

    Node findTar(Node root, int data) {
        if (root == null)
            return null;

        if (root.data == data)
            return root;

        Node left = findTar(root.left, data);
        Node right = findTar(root.right, data);

        if (left != null)
            return left;
        else
            return right;
    }

    Node construct(TreeNode root, Node parent) {
        if (root == null)
            return null;

        Node curr = new Node(root.val);
        
        curr.parent = parent;
        curr.left = construct(root.left, curr);
        curr.right = construct(root.right, curr);

        return curr;
    }

    HashSet<Integer> visited;

    void helper(Node root, int k, int count) {
       
       if(root == null || visited.contains(root.data)) return;

        visited.add(root.data);

        if(k == count){
            ans.add(root.data);
        }

        helper(root.left , k , count+1);
        helper(root.right , k , count+1 );
        helper(root.parent , k , count+1 );       

    }

}
