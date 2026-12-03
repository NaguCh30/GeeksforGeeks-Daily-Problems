class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int V = adj.size();

        int[] color = new int[V];

        return solve(0, adj, color, m, V);
    }

    private boolean solve(int node,
                          ArrayList<ArrayList<Integer>> adj,
                          int[] color,
                          int m,
                          int V) {

        // All vertices are successfully colored
        if (node == V) {
            return true;
        }

        // Try all available colors
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, adj, color)) {

                // Assign color
                color[node] = c;

                // Color the next vertex
                if (solve(node + 1, adj, color, m, V)) {
                    return true;
                }

                // Backtrack
                color[node] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int node,
                           int c,
                           ArrayList<ArrayList<Integer>> adj,
                           int[] color) {

        for (int neighbor : adj.get(node)) {

            if (color[neighbor] == c) {
                return false;
            }
        }

        return true;
    }
}
