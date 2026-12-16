class Solution {
     public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

         int n = adj.size();
         int oddCount = 0;

         // Count vertices having odd degree
         for (int i = 0; i < n; i++) {
             if (adj.get(i).size() % 2 != 0) {
                 oddCount++;
             }
         }

         // Check connectivity using DFS
         boolean[] visited = new boolean[n];

         // Find a vertex having at least one edge
         int start = -1;

         for (int i = 0; i < n; i++) {
             if (adj.get(i).size() > 0) {
                 start = i;
                 break;
             }
         }

         // Graph has no edges
         if (start == -1) {
             return 2;
         }

         dfs(start, adj, visited);

         // Check whether all non-isolated vertices are visited
         for (int i = 0; i < n; i++) {
             if (adj.get(i).size() > 0 && !visited[i]) {
                 return 0;
             }
         }

         // Determine Eulerian Path or Circuit
         if (oddCount == 0) {
             return 2;
         }

         if (oddCount == 2) {
             return 1;
         }

         return 0;
     }

     private void dfs(int node,
                      ArrayList<ArrayList<Integer>> adj,
                      boolean[] visited) {

         visited[node] = true;

         for (int neighbor : adj.get(node)) {
             if (!visited[neighbor]) {
                 dfs(neighbor, adj, visited);
             }
         }
     }
 }
