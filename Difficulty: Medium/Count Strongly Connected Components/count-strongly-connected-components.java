class Solution {

    public void dfs1(int node, ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs1(neighbor, adj, visited, stack);
            }
        }

        // Push after visiting all adjacent vertices
        stack.push(node);
    }

    public void dfs2(int node, ArrayList<ArrayList<Integer>> transpose,
                     boolean[] visited) {

        visited[node] = true;

        for (int neighbor : transpose.get(node)) {
            if (!visited[neighbor]) {
                dfs2(neighbor, transpose, visited);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Perform DFS and store finishing order
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Create transpose graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                transpose.get(neighbor).add(i);
            }
        }

        // Step 3: DFS on transpose graph
        Arrays.fill(visited, false);

        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                dfs2(node, transpose, visited);
                count++;
            }
        }

        return count;
    }
}
