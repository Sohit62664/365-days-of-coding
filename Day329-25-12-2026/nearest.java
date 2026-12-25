class Pair{
    int i , j ; 
    Pair(int i , int j){
        this.i = i ;
        this.j = j ;
    }
}
class Solution {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        // code here
        Queue<Pair> q= new ArrayDeque<>();
        
        int n = grid.length;
        int m = grid[0].length;
        
        boolean visited [][] = new boolean [n][m];
        for(int i =0 ; i< n ; i ++ ){
            for(int j =0 ; j< m ; j++ ){
                if(grid[i][j]== 1){
                    q.offer(new Pair(i , j));
                    visited[i][j] = true ;
                     
                }
            }
        }
        
        // cool
        int distance = 0 ;
        
        while(!q.isEmpty()){
            int size = q.size();
            for(int k = 0 ; k < size ; k++){
                Pair p = q.poll();
                
                int i = p.i ;
                int j = p.j ;
                
                if(grid[i][j] == 1){
                    grid[i][j] = 0;
                }else if(grid[i][j] == 0){
                    grid[i][j] = distance;
                }
                
                // neighbours 
                //put all the neighbour which are not visited 
                
                if(i> 0 && !visited[i-1][j]){
                    q.offer(new Pair(i-1 , j));
                    visited[i-1][j] = true ;
                }
                
                if(j> 0 && !visited[i][j-1]){
                    q.offer(new Pair(i , j-1));
                    visited[i][j-1] = true ;
                }
                
                if(i+1 < n  && !visited[i+1][j]){
                    q.offer(new Pair(i+1 , j));
                    visited[i+1][j] = true ;
                }
                if(j+1 < m  && !visited[i][j+1]){
                    q.offer(new Pair(i , j+1));
                    visited[i][j+1] = true ;
                }
                
            }
            
            distance++;
            // System.out.print (distance + " ");
            // break;
        }
        
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        
        for(int i =0 ; i< n ; i ++ ){
            ans.add(new ArrayList<>());
            for(int j  = 0 ; j < m ; j++ ){
                ans.get(i).add(grid[i][j]);
            }
        }
        
        return ans ; 
        
    }
}
