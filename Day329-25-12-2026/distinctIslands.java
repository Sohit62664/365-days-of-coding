class Solution {
  public int distinctIslands(ArrayList<String> grid) {
    // code here
    int n = grid.size();
    int m = grid.get(0).length();
    boolean[][] v = new boolean[n][m];
    HashSet<ArrayList<ArrayList<Integer>>> set = new HashSet<>();
    for (int i = 0; i < n; i++) {
      String s = grid.get(i);
      for (int j = 0; j < m; j++) {
        if (s.charAt(j) == 'L' && !v[i][j]) {
          ArrayList<ArrayList<Integer>> p = new ArrayList<>();
          dfs(i, j, grid, v, p);

          
        int baseI = p.get(0).get(0);
        int baseJ = p.get(0).get(1);

        for (ArrayList<Integer> list : p) {
            list.set(0, list.get(0) - baseI);
            list.set(1, list.get(1) - baseJ);
        }
          set.add(p);
        }
      }
    }
    // System.out.println(set);

    return set.size();
  }

  void dfs(int i, int j, ArrayList<String> g, boolean[][] v,
           ArrayList<ArrayList<Integer>> p) {
    p.add(new ArrayList<>(Arrays.asList(i , j)));
    v[i][j] = true;

    int n = g.size();
    int m = g.get(0).length();

    if (i > 0 && !v[i - 1][j] && g.get(i - 1).charAt(j) == 'L') {
      dfs(i - 1, j, g, v, p);
    }

    if (j > 0 && !v[i][j - 1] && g.get(i).charAt(j - 1) == 'L') {
      dfs(i, j - 1, g, v, p);
    }

    if (j + 1 < m && !v[i][j + 1] && g.get(i).charAt(j + 1) == 'L') {
      dfs(i, j + 1, g, v, p);
    }

    if (i + 1 < n && !v[i + 1][j] && g.get(i + 1).charAt(j) == 'L') {
      dfs(i + 1, j, g, v, p);
    }
  }
}
