class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(u);
        visited[u] = true;

        int distance = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int curr = queue.poll();

                // Destination reached
                if (curr == v) {
                    return distance;
                }

                for (int neighbor : adj.get(curr)) {

                    if (!visited[neighbor]) {

                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }

            distance++;
        }

        return -1;
    }
}
