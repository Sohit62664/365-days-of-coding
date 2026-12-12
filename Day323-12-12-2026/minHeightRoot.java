class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        if(adj.size() == 1){
            ans.add(0);
            return ans ; 
        }
        
        
        int V = adj.size();
        int degree[] = new int[V];
        Queue<Integer> q = new ArrayDeque();
        
        for(int i = 0 ; i<V ; i++){
            degree[i] = adj.get(i).size();
            if(degree[i]== 1){
                q.offer(i);
            }
        }
        
        
        
        
        while(V>2){
            int size= q.size();
            V-= size;
            
            while(size > 0){
                int u = q.poll();
                
                for(int v : adj.get(u)){
                    degree[v]--;
                    
                    if(degree[v] == 1){
                        q.offer(v);
                    }
                }
                
                size --;
            }
        }
        
        while(!q.isEmpty()){
            ans.add(q.poll());
        }
        
        return ans;
    }
}
