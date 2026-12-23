class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        int[] dp = new int[4]; // rolling window for i, i+1, i+2, i+3

        for (int i = n - 1; i >= 0; i--) {
            int best = Integer.MIN_VALUE;
            int take = 0;

            for (int k = 1; k <= 3 && i + k <= n; k++) {
                take += stoneValue[i + k - 1];
                int opponentLead = (i + k == n) ? 0 : dp[(i + k) % 4];
                best = Math.max(best, take - opponentLead);
            }

            dp[i % 4] = best;
        }

        int aliceLead = dp[0];
        if (aliceLead > 0) {
            return "Alice";
        } else if (aliceLead < 0) {
            return "Bob";
        } else {
            return "Tie";
        }
    }
}