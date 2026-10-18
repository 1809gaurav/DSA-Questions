import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int MOD = 1000000007;
    private long[][] table;

    public int numOfWays(int[] nums) {
        int n = nums.length;
        table = new long[n + 1][n + 1];

        // Initialize Pascal's triangle for combinations C(n, k)
        for (int i = 0; i <= n; i++) {
            table[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                table[i][j] = (table[i - 1][j - 1] + table[i - 1][j]) % MOD;
            }
        }

        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }

        // Subtract 1 because the problem asks for *reorderings* (excluding the original array itself)
        return (int) (dfs(list) - 1 + MOD) % MOD;
    }

    private long dfs(List<Integer> nums) {
        if (nums.size() <= 2) {
            return 1;
        }

        int root = nums.get(0);
        List<Integer> leftTree = new ArrayList<>();
        List<Integer> rightTree = new ArrayList<>();

        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i) < root) {
                leftTree.add(nums.get(i));
            } else {
                rightTree.add(nums.get(i));
            }
        }

        long leftWays = dfs(leftTree);
        long rightWays = dfs(rightTree);

        int leftSize = leftTree.size();
        int totalSize = nums.size() - 1;

        // Combinations: ways to choose positions for left subtree elements out of total available slots
        long combinations = table[totalSize][leftSize];

        // Total ways = combinations * leftWays * rightWays (all modulo arithmetic)
        long result = (combinations * leftWays) % MOD;
        result = (result * rightWays) % MOD;

        return result;
    }
}