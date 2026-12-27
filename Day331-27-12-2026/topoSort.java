// Dfs , Stack baced Approach

class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        Stack<Integer> st = new Stack<>();
        
        int n = adj.size() ;
        
        boolean [] vis  = new  boolean[n];
        
        for(int i =0 ; i<n ; i++ ){
            if(!vis[i]){
                dfs(i , st , adj , vis);
            }
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        
        return ans;
    }
    
    void dfs(int u , Stack<Integer> st , ArrayList<ArrayList<Integer>> adj , boolean [] visited){
        visited[u] = true ; 
        
        for(int x : adj.get(u)){
            if(!visited[x]){
                dfs(x , st , adj , visited);
            }
        }
        
        st.push(u);
    }
}



//BFS + the concept of indegree 


class Solution {
  ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
    // code here
    // Using khan's Algo
    int n = adj.size();

    int indegree[] = new int[n];

    for (int i = 0; i < n; i++) {
      for (int v : adj.get(i)) {
        indegree[v]++;
      }
    }

    // Process the indegree First

    Queue<Integer> q = new ArrayDeque<>();
    // boolean visited [] = new boolean[n] ;

    for (int i = 0; i < n; i++) {
      if (indegree[i] == 0) {
        q.offer(i);
      }
    }
    
    // the node is only processed when no indegree become 0 ;

    ArrayList<Integer> ans = new ArrayList<>();
    while (!q.isEmpty()) {
      int t = q.poll();
      ans.add(t); // Since there is no concept of visited twice so we have written outside 

      for (int x : adj.get(t)) {
        indegree[x]--;
        if (indegree[x] == 0) {
          q.offer(x);
        }

        // if the mnode came back again it's indegree becomme negative so not
        // processed
      }
    }

    return ans;
  }
}
