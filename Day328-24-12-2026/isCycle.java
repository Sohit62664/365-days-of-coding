class Pair {
  int i, j;
  Pair(int i, int j) {
    this.i = i;
    this.j = j;
  }
}

class Solution {
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    // Using BFS
    int n = adj.size();
    boolean visited[] = new boolean[n];

    for (int m = 0; m < n; m++) {
      if (!visited[m]) {

        Queue<Pair> q = new ArrayDeque<>();

        q.offer(new Pair(m, -1));

        visited[m] = true;
        while (!q.isEmpty()) {
          int size = q.size();
          Pair p = q.poll();

          for (int neigh : adj.get(p.i)) {
            if (!visited[neigh]) {
              visited[neigh] = true;
              q.offer(new Pair(neigh, p.i));
            } else if (p.j != neigh) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }
}



//Using DFS 

class Pair {
  int i, j;
  Pair(int i, int j) {
    this.i = i; // curr
    this.j = j; // parent
  }
}

class Solution {
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int n = adj.size();
    boolean flag = false;

    boolean visited[] = new boolean[n];
    for (int i = 0; i < n; i++) {
      if (!visited[i]) {
        // visited[i] = true;
         if(dfs(i, -1, adj, visited)) return true ;
      }
    }

    return false ;
  }

  boolean dfs(int u, int parent, ArrayList<ArrayList<Integer>> adj,
              boolean[] visited) {
        
        visited[u] = true ;
    for (int nei : adj.get(u)) {
      if (!visited[nei]) {
        
        if (dfs(nei, u, adj, visited))
          return true;
      } else if (nei != parent)
        return true;
    }
    return false;
  }
}
