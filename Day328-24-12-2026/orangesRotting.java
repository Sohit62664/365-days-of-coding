class Pair{
    int i ;
    int j ; 

    Pair(int i , int j){
        this.i = i ;
        this.j = j ;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Pair> q = new ArrayDeque<>();
        int m= grid.length;
        int n = grid[0].length; 
        boolean visited [][] = new boolean [m][n] ;
        for(int i =0 ; i < m ; i++ ){
            for(int j = 0 ; j < n ; j++ ){
                if(grid[i][j] == 2 ){
                    q.offer(new Pair(i , j));
                    visited[i][j] = true ;
                }
            }
        }

        int time = 0 ; 
        while(!q.isEmpty()){
            int size = q.size();
            time++ ;

            for(int l =0 ; l< size ; l++ ){
                Pair p = q.poll();
                int i = p.i ;
                int j = p.j;

                if(i-1 >= 0 && !visited[i-1][j] && grid[i-1][j] == 1 ){
                    grid[i- 1][j] = 2 ; 
                    visited[i-1][j] = true ;
                    q.offer(new Pair(i-1 , j));
                }

                if(i+1 < m && !visited[i+1][j] && grid[i+1][j] == 1 ){
                    grid[i+ 1][j] = 2 ; 
                    visited[i+1][j] = true ;
                    q.offer(new Pair(i+1 , j));
                }

                if(j -1 >= 0 && !visited[i][j-1] && grid[i][j-1] == 1 ){
                    grid[i][j-1] = 2 ; 
                    visited[i][j-1] = true ;
                    q.offer(new Pair(i , j-1));
                }

                if(j + 1 < n  && !visited[i][j+1] && grid[i][j+1] == 1 ){
                    grid[i][j+1] = 2 ; 
                    visited[i][j+1] = true ;
                    q.offer(new Pair(i , j+1));
                }

            }
            System.out.println(time);
        }
        
        for(int i =0 ; i < m ; i++ ){
            for(int j = 0 ; j < n ; j++ ){
                if(grid[i][j] == 1 ){
                    return -1 ;
                }
            }
        }
        return time == 0 ? 0 : time - 1  ;
    }
}
