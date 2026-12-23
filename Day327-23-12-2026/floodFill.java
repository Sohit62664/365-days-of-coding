class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length ;

        int source = image[sr][sc];
        boolean [][] visited = new boolean[m][n];
        dfs(m , n , sr , sc , source ,color , image , visited);
        return image;
    }

    void dfs(int m , int n , int sr , int sc ,int source , int color , int [][] image , boolean [][] visited){
        if(sr< 0 || sc <0 || sr >= m || sc >= n || visited[sr][sc]) return;
        if(image[sr][sc] == source){
            image[sr][sc] = color ; 
            visited[sr][sc] = true ;
           dfs(m , n , sr-1 , sc , source , color , image , visited);
           dfs(m , n , sr+1 , sc , source , color , image , visited);
           dfs(m , n , sr , sc-1 , source , color , image , visited);
           dfs(m , n , sr , sc+1 , source , color , image , visited);
        }
    }
}
