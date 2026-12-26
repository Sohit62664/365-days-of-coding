class Solution {
    public boolean isBipartite(int[][] graph) {
        // Using DFs
        // the given graph is already in the form of adj list 
        int n = graph.length;

        int color [] = new int[n];
        Arrays.fill(color , -1);
        color[0] = 0 ; 
        boolean visited[] = new boolean[n];

        for(int i =0 ; i< n ;i++){
            if(!visited[i]){
                if(!dfs(i , -1 , visited , color , graph)) return false ;
            }
        }

        return true;
    }

    boolean dfs(int u , int pre, boolean [] visited , int [] color , int[][] graph){
        color[u]= (pre == 0) ? 1  : 0 ;
        visited[u] = true;
        for(int x : graph[u]){
            if(!visited[x]){
                if(!dfs(x , color[u] , visited , color , graph)) return false ;
            }else{
                if(color[u] == color[x]) return false;
            }
        }
        return true ;
    }
}
