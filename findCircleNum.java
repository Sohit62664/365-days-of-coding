class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        int n = isConnected.length;
        for (int i = 0; i <= n; i++) {
            ans.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // int u = isConnected[i][j];
                // int v = isConnected[i][1];
                if (isConnected[i][j] == 1) {
                    ans.get(i).add(j);
                    ans.get(j).add(i);
                }
            }
        }

        int count = 0;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                visit(i, ans, visited);
            }
        }

        return count;
    }

    void visit(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[u] = true;

        for (int x : adj.get(u)) {
            if (!visited[x]) {
                visit(x, adj, visited);
            }
        }

    }
}
