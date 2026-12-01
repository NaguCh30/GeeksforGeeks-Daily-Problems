class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        boolean[] visited = new boolean[V];

        // Check every connected component
        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                Queue<int[]> queue = new LinkedList<>();

                // Store {currentNode, parentNode}
                queue.offer(new int[]{i, -1});
                visited[i] = true;

                while (!queue.isEmpty()) {

                    int[] current = queue.poll();

                    int node = current[0];
                    int parent = current[1];

                    for (int neighbor : adj.get(node)) {

                        if (!visited[neighbor]) {

                            visited[neighbor] = true;

                            queue.offer(
                                new int[]{neighbor, node}
                            );

                        } else if (neighbor != parent) {

                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
