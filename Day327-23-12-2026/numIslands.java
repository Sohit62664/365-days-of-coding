class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean visited[][] = new boolean[m][n];
        int island = 0 ; 
        for(int i = 0 ; i< m ; i++){
            for(int j = 0 ; j< n  ; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    island++ ;
                    visit(i, j , grid , visited);
                }
            }
        }
        return island;
    }

    void visit(int i , int j , char[][] grid , boolean [][]visited){
        int m = grid.length ;
        int n = grid[0].length;

        if(i < 0 || j < 0 || i >= m || j>= n){
            return ;
        }

        if(visited[i][j]) return ; 

        visited[i][j] = true;

        if(i- 1 >= 0 && grid[i-1][j] == '1'){
            visit(i-1 , j , grid , visited);
        }

        if(i+ 1 < m &&  grid[i+1][j] == '1'){
            visit(i+1 , j , grid , visited);
        }

        if( j-1 >=  0 &&  grid[i][j-1] == '1'){
            visit(i , j-1 , grid , visited);
        }

        if( j+1 < n && grid[i][j+1] == '1'){
            visit(i  , j+1 , grid , visited);
        }
    }
}
