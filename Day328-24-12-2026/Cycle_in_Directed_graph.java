class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        boolean visited[] = new boolean[n];
        boolean pathVis[] = new boolean[n];
        
        for(int i =0 ; i< n ; i++){
            if(!visited[i]){
                if(dfs(i , adj , visited , pathVis)) return true ;
            }
        }
        
        return false ;
    }
    
    boolean dfs(int curr ,  ArrayList<ArrayList<Integer>> adj , boolean [] visited  , boolean [] pathVis){
        visited[curr] = true ;
        pathVis[curr] = true ;
        for(int neig : adj.get(curr)){
            if(!visited[neig]){
                
                if(dfs(neig ,   adj , visited , pathVis)) return true ;
            }else if(pathVis[neig]){
                return true ;
            }
        }
        
        pathVis[curr]= false  ;
        return false ;
    }
}
