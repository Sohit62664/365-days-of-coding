class Solution {
    
    int dp[][] ;
  public int uniquePaths(int[][] grid) {
    // code here
    int m = grid.length;
    int n = grid[0].length;
    
    if(grid[0][0] == 1 || grid[m-1][n-1] == 1) return 0;

    dp = new int[m + 1][n + 1];
    for (int[] x : dp) {
      Arrays.fill(x, -1);
    }
    return f(m - 1, n - 1 , grid);
  }

  int f(int i, int j , int [][] grid) {
    if (i < 0 || j < 0)
      return 0;

    if (i == 0 && j == 0)
      return 1;
      
      if(grid[i][j] == 1) return 0;
    if (dp[i][j] != -1)
      return dp[i][j];
    int up = f(i - 1, j , grid );
    int left = f(i, j - 1 , grid);

    return dp[i][j] = up + left;
  }
};
