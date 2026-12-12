class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        ArrayList<Integer> result = new ArrayList<>();

        // Edge case: Single vertex
        if (n == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[n];

        Queue<Integer> queue = new LinkedList<>();

        // Step 1: Calculate degree and insert leaf nodes
        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int remaining = n;

        // Step 2: Remove leaf layers
        while (remaining > 2) {

            int size = queue.size();

            remaining -= size;

            // Process all leaves in the current layer
            for (int i = 0; i < size; i++) {

                int node = queue.poll();

                for (int neighbor : adj.get(node)) {

                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Step 3: Remaining nodes are minimum height roots
        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }

        return result;
    }
}
