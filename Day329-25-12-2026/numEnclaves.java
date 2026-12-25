class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean v [][] = new boolean [n][m];

        for(int i =0 ; i< n ; i ++ ){ // walking over each row
            if(grid[i][0]== 1 && !v[i][0] ){
                dfs(i , 0 , v , grid);
            }

            if(grid[i][m-1]== 1 && !v[i][m-1] ){
                dfs(i , m-1 , v , grid);
            }
        }


        for(int j = 0 ; j < m ; j ++ ){
            if(grid[0][j] == 1 && !v[0][j]){
                dfs(0 , j , v , grid);
            }

            if(grid[n-1][j] == 1 && !v[n-1][j]){
                dfs(n-1 , j , v , grid);
            }
        }
        int count = 0 ;
        for(int i =0 ; i< n ; i++ ){
            for(int j =0 ; j < m ; j++ ){
                if(!v[i][j] && grid[i][j] == 1 ){
                    count++;
                }
            }
        }

        return count ;
    }

    void dfs(int i , int j , boolean v[][] , int [][] grid ){
        v[i][j] = true ;
        int n = grid.length;
        int m = grid[0].length;
        if(i > 0 && !v[i-1][j] && grid[i-1][j] == 1){
            dfs(i-1 , j , v , grid);
        }

        if(j > 0 && !v[i][j-1] && grid[i][j-1] == 1){
            dfs(i , j-1 , v , grid);
        }

        if(i+1 < n && !v[i+1][j] && grid[i+1][j] == 1){
            dfs(i+1 , j , v , grid);
        }
        if(j+1 < m && !v[i][j+1] && grid[i][j+1] == 1){
            dfs(i , j+1 , v , grid);
        }
    }
}
