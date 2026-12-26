class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        // Using Bfs
        
        Queue<Integer> q = new ArrayDeque<>();
        
        int n = adj.size();
        boolean [] visited = new boolean[n];
        q.offer(0);
        visited[0] = true ;
        
        int color [] = new int[n];
        
        Arrays.fill(color , -1);
        
        color[0] = 0 ; 
        
        while(!q.isEmpty()){
            int node = q.poll();
            
            for(int x : adj.get(node)){
                if(!visited[x]){
                    visited[x] = true;
                    color[x] = (color[node] == 0) ? 1 : 0 ;
                    
                    q.offer(x);
                }else{
                    if(color[x]== color[node]) return false;
                }
            }
        }
        
        return true;
    }
}
