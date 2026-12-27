class Solution {
    public List<Integer> eventualSafeNodes(int[][] grid) {
        int n = grid.length;

        boolean visited[] = new boolean[n];
        boolean ans[] = new boolean[n];
        boolean path[] = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, path, grid, visited, ans);
                // System.out.println(Arrays.toString(path));
            }
        }

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (ans[i]) {
                list.add(i);
            }
        }
        // System.out.println(Arrays.toString(ans));
        return list;
    }

    boolean dfs(int u, boolean[] path, int[][] grid, boolean[] v, boolean[] ans) {
        v[u] = true;
        path[u] = true;
        // boolean t = ans[u];
        ans[u] = false;

        for (int x : grid[u]) {
            if (!v[x]) {
                if (dfs(x, path, grid, v, ans))
                    return true;
            } else {
                if (path[x])
                    return true;
            }
        }
        path[u] = false;
        // if(!t){
        ans[u] = true;
        // }

        return false;
    }
}
