import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Total path length must be even
        if ((m + n - 1) % 2 != 0) {
            return false;
        }

        // Must start with '(' and end with ')'
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false;
        }

        int maxBal = (m + n) / 2;
        // visited[row][col][balance]
        boolean[][][] visited = new boolean[m][n][maxBal + 1];

        // Store encoded state in Queue: (row * 10000 + col * 100 + balance)
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, 1}); // Start at (0, 0) with initial '(' -> balance = 1
        visited[0][0][1] = true;

        int[][] directions = {{1, 0}, {0, 1}};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            int bal = curr[2];

            // Reached destination with a perfectly balanced string
            if (r == m - 1 && c == n - 1 && bal == 0) {
                return true;
            }

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr < m && nc < n) {
                    int delta = (grid[nr][nc] == '(') ? 1 : -1;
                    int nbal = bal + delta;

                    // Balance must remain valid (>= 0 and <= max balancing bound)
                    if (nbal >= 0 && nbal <= maxBal && !visited[nr][nc][nbal]) {
                        visited[nr][nc][nbal] = true;
                        queue.offer(new int[]{nr, nc, nbal});
                    }
                }
            }
        }

        return false;
    }
}