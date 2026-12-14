class Solution {

    ArrayList<Integer>[] adj, rev;
    boolean[] visited;
    ArrayList<Integer> order;
    int[] component;
    int[] size;
    int compCount;

    void dfs1(int u) {
        visited[u] = true;

        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs1(v);
            }
        }

        order.add(u);
    }

    void dfs2(int u, int id) {
        visited[u] = true;
        component[u] = id;
        size[id]++;

        for (int v : rev[u]) {
            if (!visited[v]) {
                dfs2(v, id);
            }
        }
    }

    int reachableRooms(int n, int gates[][]) {

        adj = new ArrayList[n + 1];
        rev = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        // Build original and reversed graphs
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(v);
            rev[v].add(u);
        }

        // First DFS: Find finishing order
        visited = new boolean[n + 1];
        order = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i);
            }
        }

        // Second DFS: Identify SCCs
        visited = new boolean[n + 1];
        component = new int[n + 1];
        size = new int[n + 1];
        compCount = 0;

        Collections.reverse(order);

        for (int u : order) {
            if (!visited[u]) {
                dfs2(u, compCount);
                compCount++;
            }
        }

        // Calculate outgoing edges of each SCC
        int[] outDegree = new int[compCount];

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            if (component[u] != component[v]) {
                outDegree[component[u]]++;
            }
        }

        // Find the unique sink SCC
        int answer = 0;
        int sinkCount = 0;

        for (int i = 0; i < compCount; i++) {
            if (outDegree[i] == 0) {
                answer = size[i];
                sinkCount++;
            }
        }

        return sinkCount == 1 ? answer : 0;
    }
}
