class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        
        int n = adj.size();
        
        boolean visited[ ] = new boolean [n];
        boolean path[ ] = new boolean [n];
        
        
        for(int i =0 ; i< n ; i++){
            if (detector( i , adj , visited , path )){
                return true ;
            }
        }
        
        return false ;
        
    }
    
    boolean detector(int u , ArrayList<ArrayList<Integer>> adj , boolean visited [] , boolean [] path){
        visited[u] = true ;
        path[u] = true ;
        
        for(int x : adj.get(u)){
            if(!visited[x]){
                if(detector(x , adj , visited , path )) return true ;
            }else if(path[x]) return true ;
        }
        
        path[u] = false ;
        return false ;
    }
}
