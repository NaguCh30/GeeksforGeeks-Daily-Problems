class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] tree = new int[n + 1];
        // Every position starts empty (value 1), so tree[i] = lowbit(i)
        for (int i = 1; i <= n; i++) {
            tree[i] = i & -i;
        }

        int[] res = new int[n];
        int highBit = Integer.highestOneBit(n);
        int idx = 0;

        for (int k = 1; k <= n; k++) {
            int m = n - k + 1;              // empty positions left
            idx = (int) ((idx + (long) k) % m);

            // Find the (idx + 1)-th empty position using binary lifting
            int pos = 0;
            int need = idx + 1;
            for (int step = highBit; step > 0; step >>= 1) {
                if (pos + step <= n && tree[pos + step] < need) {
                    pos += step;
                    need -= tree[pos];
                }
            }

            res[pos] = k;                   // 1-based pos + 1 is 0-based pos

            // Mark the position as filled
            for (int i = pos + 1; i <= n; i += i & -i) {
                tree[i]--;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int x : res) {
            ans.add(x);
        }
        return ans;
    }
}