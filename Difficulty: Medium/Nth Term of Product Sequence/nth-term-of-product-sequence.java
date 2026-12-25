class Solution {

    static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {

        int k = arr.length;

        if (n < k) {
            return (int) Math.floorMod(arr[n], MOD);
        }

        long[] dp = new long[n + 1];

        long product = 1;
        int zeroCount = 0;

        // Initialize the first window
        for (int i = 0; i < k; i++) {

            dp[i] = Math.floorMod(arr[i], MOD);

            if (dp[i] == 0) {
                zeroCount++;
            } else {
                product = (product * dp[i]) % MOD;
            }
        }

        // Calculate remaining terms
        for (int i = k; i <= n; i++) {

            // Calculate current term
            dp[i] = (zeroCount > 0) ? 0 : product;

            // Remove outgoing element
            long outgoing = dp[i - k];

            if (outgoing == 0) {
                zeroCount--;
            } else {
                product = (product * modInverse(outgoing)) % MOD;
            }

            // Add current element
            if (dp[i] == 0) {
                zeroCount++;
            } else {
                product = (product * dp[i]) % MOD;
            }
        }

        return (int) dp[n];
    }

    // Calculate modular inverse using Fermat's theorem
    private long modInverse(long x) {
        return power(x, MOD - 2);
    }

    // Binary exponentiation
    private long power(long base, long exp) {

        long result = 1;

        while (exp > 0) {

            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}
