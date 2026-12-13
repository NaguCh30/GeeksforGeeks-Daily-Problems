class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] distance = new int[n];
        int[] runId = new int[n];

        int maxCycle = -1;

        for (int i = 0; i < n; i++) {

            if (visited[i]) {
                continue;
            }

            int curr = i;
            int steps = 0;

            while (curr != -1 && !visited[curr]) {

                visited[curr] = true;
                distance[curr] = steps++;
                runId[curr] = i;

                // Check for outgoing edge
                if (adj.get(curr).isEmpty()) {
                    curr = -1;
                } else {
                    curr = adj.get(curr).get(0);
                }
            }

            // Cycle exists in the current traversal
            if (curr != -1 && runId[curr] == i) {

                int cycleLength = steps - distance[curr];

                maxCycle = Math.max(maxCycle, cycleLength);
            }
        }

        return maxCycle;
    }
}
