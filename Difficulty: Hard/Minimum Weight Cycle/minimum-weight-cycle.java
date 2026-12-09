class Solution {

    public int[] dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src,
        int bu,
        int bv
    ) {

        int n = adj.size();
        int[] dist = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int d = curr[0];
            int node = curr[1];

            if (d > dist[node]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(node)) {

                int nxt = edge.get(0);
                int wt = edge.get(1);

                // Skip the removed edge in both directions
                if ((node == bu && nxt == bv) ||
                    (node == bv && nxt == bu)) {
                    continue;
                }

                if (dist[nxt] > d + wt) {

                    dist[nxt] = d + wt;

                    pq.offer(new int[]{dist[nxt], nxt});
                }
            }
        }

        return dist;
    }

    public int findMinCycle(
        ArrayList<ArrayList<ArrayList<Integer>>> adj
    ) {

        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                // Process each undirected edge only once
                if (u < v) {

                    int[] dist = dijkstra(adj, u, u, v);

                    if (dist[v] != Integer.MAX_VALUE) {

                        ans = Math.min(ans, dist[v] + w);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
