class Solution {
    static final int MOD = 1_000_000_007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return dfs(u, v, adj, dp);
    }

    private int dfs(int node, int v,
                    ArrayList<ArrayList<Integer>> adj,
                    int[] dp) {

        if (node == v) {
            return 1;
        }

        if (dp[node] != -1) {
            return dp[node];
        }

        long count = 0;

        for (int next : adj.get(node)) {
            count = (count + dfs(next, v, adj, dp)) % MOD;
        }

        return dp[node] = (int) count;
    }
}
