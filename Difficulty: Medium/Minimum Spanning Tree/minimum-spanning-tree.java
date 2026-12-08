class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        // Start from vertex 0 with weight 0
        pq.offer(new int[]{0, 0});

        int mstWeight = 0;

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int weight = current[0];
            int node = current[1];

            // Skip already visited vertices
            if (visited[node]) {
                continue;
            }

            // Include this vertex in MST
            visited[node] = true;
            mstWeight += weight;

            // Explore adjacent vertices
            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbour = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[neighbour]) {
                    pq.offer(new int[]{edgeWeight, neighbour});
                }
            }
        }

        return mstWeight;
    }
}
