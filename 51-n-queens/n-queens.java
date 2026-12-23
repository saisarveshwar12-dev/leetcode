import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        boolean[] cols = new boolean[n];
        boolean[] diag = new boolean[2 * n - 1];
        boolean[] antiDiag = new boolean[2 * n - 1];

        backtrack(0, n, board, cols, diag, antiDiag, result);
        return result;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            boolean[] cols,
            boolean[] diag,
            boolean[] antiDiag,
            List<List<String>> result
    ) {
        if (row == n) {
            List<String> config = new ArrayList<>(n);
            for (char[] r : board) {
                config.add(new String(r));
            }
            result.add(config);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;
            if (cols[col] || diag[d1] || antiDiag[d2]) {
                continue;
            }

            board[row][col] = 'Q';
            cols[col] = diag[d1] = antiDiag[d2] = true;

            backtrack(row + 1, n, board, cols, diag, antiDiag, result);

            board[row][col] = '.';
            cols[col] = diag[d1] = antiDiag[d2] = false;
        }
    }
}