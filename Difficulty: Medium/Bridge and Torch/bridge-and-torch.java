class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;

        if (n == 1) return times[0];
        if (n == 2) return times[1];
        if (n == 3) return times[0] + times[1] + times[2];

        int ans = 0;

        while (n > 3) {
            int option1 = times[1] + times[0]
                        + times[n - 1] + times[1];

            int option2 = times[n - 1] + times[0]
                        + times[n - 2] + times[0];

            ans += Math.min(option1, option2);

            n -= 2;
        }

        if (n == 3) {
            ans += times[0] + times[1] + times[2];
        } else if (n == 2) {
            ans += times[1];
        } else if (n == 1) {
            ans += times[0];
        }

        return ans;
    }
}