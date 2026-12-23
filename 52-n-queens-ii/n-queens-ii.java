class Solution {
    public int totalNQueens(int n) {
        return backtrack(0, n, 0, 0, 0);
    }

    private int backtrack(int row, int n, int cols, int diag, int antiDiag) {
        if (row == n) {
            return 1;
        }

        int count = 0;
        int available = ((1 << n) - 1) & ~(cols | diag | antiDiag);

        while (available != 0) {
            int bit = available & -available;
            available ^= bit;
            count += backtrack(row + 1, n, cols | bit, (diag | bit) << 1, (antiDiag | bit) >>> 1);
        }

        return count;
    }
}