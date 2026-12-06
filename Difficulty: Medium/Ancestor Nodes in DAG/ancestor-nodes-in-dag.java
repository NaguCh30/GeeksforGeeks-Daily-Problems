class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {

            boolean[] visited = new boolean[V];

            dfs(i, adj, visited);

            for (int j = 0; j < V; j++) {

                if (visited[j] && i != j) {
                    ans.get(j).add(i);
                }
            }
        }

        return ans;
    }

    void dfs(int u, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited) {

        visited[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v, adj, visited);
            }
        }
    }
}
