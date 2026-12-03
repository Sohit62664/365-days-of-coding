import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Queue;

/**
 * amazon_tree_problem
 */

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Pair {
    TreeNode node;
    int nodes;

    Pair(TreeNode node,  int nodes) {
        this.node = node;
        this.nodes = nodes;
    }
}

public class amazon_tree_problem {
    static HashMap<TreeNode, Pair> map;

    static void Solver(TreeNode root) {
        if (root == null)
            return;
        map = new HashMap<>();
        helper(root);
        count = 0;
        Printer(root);
        System.out.println(count);
        

    }

    static Pair helper(TreeNode root) {
        if (root == null)
            return new Pair(null, 0);

        Pair left = helper(root.left);
        Pair right = helper(root.right);

        int nodes = left.nodes + right.nodes + 1;

        Pair temp = new Pair(root,nodes);

        map.put(root, temp);
        return temp;
    }

    static int count = 0;

    static void Printer(TreeNode root) {
        if (root == null)
            return;
        

        if (root.left != null && root.right != null) {

            Pair left = map.get(root.left);
            Pair right = map.get(root.right);

            if (left.nodes % 2 != right.nodes % 2) {
                count++;
            }
        }

        Printer(root.left);
        Printer(root.right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root.left.left.left = new TreeNode(8);

        Solver(root);
    }
}
