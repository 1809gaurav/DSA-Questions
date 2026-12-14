class Solution {
    public int countPyramids(int[][] grid) {
        return countDirected(grid, true) + countDirected(grid, false);
    }

    // downward = true  -> standard pyramids (apex at top, expands downward)
    // downward = false -> inverse pyramids (apex at bottom, expands upward)
    private int countDirected(int[][] grid, boolean downward) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        int startRow = downward ? m - 1 : 0;
        int endRow = downward ? -1 : m;
        int step = downward ? -1 : 1;

        for (int r = startRow; r != endRow; r += step) {
            int nextRow = downward ? r + 1 : r - 1;
            boolean hasNextRow = downward ? (nextRow < m) : (nextRow >= 0);

            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (!hasNextRow || c == 0 || c == n - 1) {
                    dp[r][c] = 1;
                } else {
                    dp[r][c] = 1 + Math.min(
                        dp[nextRow][c],
                        Math.min(dp[nextRow][c - 1], dp[nextRow][c + 1])
                    );
                }

                if (dp[r][c] >= 2) {
                    total += dp[r][c] - 1;
                }
            }
        }

        return total;
    }
}