// Dfs , Stack baced Approach

class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        Stack<Integer> st = new Stack<>();
        
        int n = adj.size() ;
        
        boolean [] vis  = new  boolean[n];
        
        for(int i =0 ; i<n ; i++ ){
            if(!vis[i]){
                dfs(i , st , adj , vis);
            }
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        
        return ans;
    }
    
    void dfs(int u , Stack<Integer> st , ArrayList<ArrayList<Integer>> adj , boolean [] visited){
        visited[u] = true ; 
        
        for(int x : adj.get(u)){
            if(!visited[x]){
                dfs(x , st , adj , visited);
            }
        }
        
        st.push(u);
    }
}
