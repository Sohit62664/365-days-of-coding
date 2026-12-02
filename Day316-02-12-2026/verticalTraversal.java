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

 class Pair{
    TreeNode node;
    int row;
    int col ;

    Pair(TreeNode node , int row , int col){
        this.node = node ;
        this.row = row ; 
        this.col = col ;
    }
 }


class Solution {
    PriorityQueue<Pair> pq ;
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        pq = new PriorityQueue<>((a,b)->{
            if(a.col != b.col){
                return Integer.compare(a.col , b.col);
            }else if(a.row!= b.row) {
                return Integer.compare (a.row , b.row );
            }else{
                return Integer.compare(a.node.val , b.node.val);
            }
        });

        f(root , 0 , 0 );

        List<List<Integer>> ans = new ArrayList<>();


        while (!pq.isEmpty()){
            List<Integer> ls = new ArrayList<>();
            int col = pq.peek().col;
            while(!pq.isEmpty() && col == pq.peek().col ){
                Pair p = pq.poll();
                ls.add(p.node.val);
            }

            ans.add(ls);
        }

        return ans;
    }

    void f(TreeNode root , int row , int col){
        if(root== null) return ;
        pq.offer(new Pair(root , row , col));
        if(root.left != null){
            f(root.left , row+1 , col -1);
        }

        if(root.right != null){
            f(root.right , row +1 , col+1 );
        }
    }
}
