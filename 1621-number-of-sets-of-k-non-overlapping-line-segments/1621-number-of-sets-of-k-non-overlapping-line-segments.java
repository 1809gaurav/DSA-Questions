class Solution {
    private static final int MOD = 1_000_000_007;

    public int numberOfSets(int n, int k) {
        int N = n + k - 1;
        int R = 2 * k;

        if (R > N) return 0;

        long numerator = 1;
        long denominator = 1;

        for (int i = 1; i <= R; i++) {
            numerator = (numerator * (N - R + i)) % MOD;
            denominator = (denominator * i) % MOD;
        }

        // Divide numerator by denominator modulo 10^9 + 7 using Fermat's Little Theorem
        return (int) (numerator * modInverse(denominator, MOD) % MOD);
    }

    private long modInverse(long base, int mod) {
        return power(base, mod - 2, mod);
    }

    private long power(long base, long exp, int mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}