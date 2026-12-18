class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        int n = adj.size();
        
        boolean [] visited= new boolean[n+1];
        visited[0] = true ;
        
        q.offer(0);
        
        while(!q.isEmpty()){
            int t = q.poll();
            
            ans.add(t);
            
            for(int x : adj.get(t) ){
                if(!visited[x]){
                    q.offer(x);
                    visited[x] = true;
                }
            }
        }
        return ans;
    }
}
