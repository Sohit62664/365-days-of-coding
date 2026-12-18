class Solution {
    ArrayList<Integer> ans ; 
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ans  = new ArrayList<>();
        int n = adj.size();
        boolean [] visited = new boolean[n+1];
        ans.add(0);
        visited[0] = true;
        dfss(0 , adj , visited);
        return ans;
    }
    
    void dfss(int u , ArrayList<ArrayList<Integer>> adj , boolean visited [] ){
        for(int x : adj.get(u)){
            if(!visited[x]){
                ans.add(x);
                visited[x] = true;
                dfss(x , adj , visited);
            }
        }
    }
}
