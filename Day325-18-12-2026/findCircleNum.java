class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i= 0; i< n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int u = 0 ; u < n  ; u++){
            for(int v= 0 ; v < n ; v++){
                if(isConnected[u][v] == 1){
                    adj.get(u).add(v);
                    adj.get(v).add(u);
                }
            }           
        }

        boolean [] visited = new boolean[n];
        int Provinces =0 ; 
        for(int i =0 ; i< n ; i++){
            if(!visited[i]){
                // visited[i] = true;
                Provinces++;
                treverse(i , adj , visited);
            }
        }

        return Provinces;
    }

    void treverse(int u , ArrayList<ArrayList<Integer>> adj , boolean visited[] ){
        visited[u] = true;

        for(int x : adj.get(u)){
            if(!visited[x]){
            treverse(x , adj , visited);
            }
        }
    }
}
