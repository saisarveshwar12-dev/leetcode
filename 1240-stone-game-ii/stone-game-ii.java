class Solution {
    public int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }

        int[][] memo = new int[n][n + 1];
        return dfs(0, 1, suffix, memo);
    }

    private int dfs(int i, int m, int[] suffix, int[][] memo) {
        int n = suffix.length - 1;
        if (i >= n) {
            return 0;
        }
        int clampedM = Math.min(m, n);
        if (i + 2 * clampedM >= n) {
            return suffix[i];
        }
        if (memo[i][clampedM] != 0) {
            return memo[i][clampedM];
        }

        int best = 0;
        for (int x = 1; x <= 2 * clampedM; x++) {
            int opponent = dfs(i + x, Math.max(clampedM, x), suffix, memo);
            best = Math.max(best, suffix[i] - opponent);
        }

        memo[i][clampedM] = best;
        return best;
    }
}