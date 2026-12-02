 class Solution {
     public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

         int n = adj.size();

         int[] color = new int[n];
         Arrays.fill(color, -1);

         Queue<Integer> queue = new LinkedList<>();

         for (int i = 0; i < n; i++) {

             // Skip already visited vertices
             if (color[i] != -1) {
                 continue;
             }

             // Start a new connected component
             color[i] = 0;
             queue.offer(i);

             while (!queue.isEmpty()) {

                 int node = queue.poll();

                 for (int neighbor : adj.get(node)) {

                     // If neighbor is not colored
                     if (color[neighbor] == -1) {

                         // Assign opposite color
                         color[neighbor] = 1 - color[node];

                         queue.offer(neighbor);
                     }

                     // If adjacent vertices have same color
                     else if (color[neighbor] == color[node]) {
                         return false;
                     }
                 }
             }
         }

         return true;
     }
 }
