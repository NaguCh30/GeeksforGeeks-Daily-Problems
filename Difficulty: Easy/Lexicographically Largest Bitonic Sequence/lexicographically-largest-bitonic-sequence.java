class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if (n < 3 || n > 2L * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];
        int peak = Math.max(1, n - 1 - (r - l));
        ans[peak] = r;

        for (int i = peak - 1; i >= 0; i--) {
            ans[i] = ans[i + 1] - 1;
        }

        for (int i = peak + 1; i < n; i++) {
            ans[i] = ans[i - 1] - 1;
        }

        return ans;
    }
}