class Solution {
  public void fill(char[][] board) {
    // Code here
    int m = board.length;    // rows
    int n = board[0].length; // cols
    boolean visited[][] = new boolean[m][n];
    for (int i = 0; i < n; i++) {
      if (board[0][i] == 'O' && !visited[0][i]) {
        dfs(0, i, m, n, board, visited);
      }
      if (board[m - 1][i] == 'O' && !visited[m - 1][i]) {
        dfs(m - 1, i, m, n, board, visited);
      }
    }

    for (int i = 0; i < m; i++) {
      if (board[i][0] == 'O' && !visited[i][0]) {
        dfs(i, 0, m, n, board, visited);
      }
      if (board[i][n - 1] == 'O' && !visited[i][n - 1]) {
        dfs(i, n - 1, m, n, board, visited);
      }
    }

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (!visited[i][j]) {
          board[i][j] = 'X';
        }
      }
    }
  }

  void dfs(int i, int j, int m, int n, char[][] board, boolean[][] v) {
    // if( board[i][j] == 'X') return ;
    v[i][j] = true;

    if (i > 0 && board[i - 1][j] == 'O' && !v[i - 1][j]) {
      dfs(i - 1, j, m, n, board, v);
    }

    if (i + 1 < m && board[i + 1][j] == 'O' && !v[i + 1][j]) {
      dfs(i + 1, j, m, n, board, v);
    }

    if (j > 0 && board[i][j - 1] == 'O' && !v[i][j - 1]) {
      dfs(i, j - 1, m, n, board, v);
    }

    if (j + 1 < n && board[i][j + 1] == 'O' && !v[i][j + 1]) {
      dfs(i, j + 1, m, n, board, v);
    }
  }
}
