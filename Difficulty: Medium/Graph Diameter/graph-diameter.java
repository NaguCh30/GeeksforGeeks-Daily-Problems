
class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        // First BFS: Find the farthest node from node 0
        int[] first = bfs(0, adj, n);

        // Second BFS: Find the diameter from the farthest node
        int[] second = bfs(first[0], adj, n);

        return second[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj, int n) {
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthestNode = start;
        int maxDistance = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int node = queue.poll();

                farthestNode = node;

                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }

            if (!queue.isEmpty()) {
                maxDistance++;
            }
        }

        return new int[]{farthestNode, maxDistance};
    }
}
