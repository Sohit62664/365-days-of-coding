/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Node {
    int data;
    Node left, right, parent;

    Node(int data) {
        this.data = data;
    }
}

class Solution {
    int max;
    HashSet<Integer> visited;

    public int amountOfTime(TreeNode root, int start) {
        Node newNode = construct(root, null);
        Node st = finder(newNode, start);

        visited = new HashSet<>();
        max = 0;
        Solver(st, 0);
        return max == 0 ? 0 : max;
    }
    

    void Solver(Node root, int count) {
        if (root == null || visited.contains(root.data))
            return;

        visited.add(root.data);

        max = Math.max(max, count);
        System.out.println(count);
        Solver(root.left, count + 1);
        Solver(root.right, count + 1);
        Solver(root.parent, count + 1);

    }

    Node finder(Node root, int target) {
        if (root == null)
            return null;

        if (root.data == target) {
            return root;
        }

        Node left = finder(root.left, target);
        Node right = finder(root.right, target);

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
}
