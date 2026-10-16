class Solution {
    private static final int MOD = 1_000_000_007;

    static class Node {
        long countTotal = 0;
        long sqTotal = 0;
        long lazy = 0;
        Node left = null;
        Node right = null;
    }

    private void push(int tleft, int tright, Node node) {
        if (node.left == null) node.left = new Node();
        if (node.right == null) node.right = new Node();

        if (node.lazy != 0) {
            long L = tright - tleft + 1;
            long x = node.lazy;
            
            // (a + x)^2 = a^2 + 2ax + x^2
            long newSqTotal = (node.sqTotal + 2 * x * node.countTotal + L * x * x) % MOD;
            long newCountTotal = (node.countTotal + L * x) % MOD;

            node.sqTotal = newSqTotal;
            node.countTotal = newCountTotal;

            if (tleft != tright) {
                node.left.lazy += x;
                node.right.lazy += x;
            }
            node.lazy = 0;
        }
    }

    private void update(int tleft, int tright, Node node, int ql, int qr) {
        push(tleft, tright, node);
        if (qr < tleft || tright < ql) {
            return;
        }
        if (ql <= tleft && tright <= qr) {
            node.lazy += 1;
            push(tleft, tright, node);
            return;
        }

        int mid = tleft + (tright - tleft) / 2;
        update(tleft, mid, node.left, ql, qr);
        update(mid + 1, tright, node.right, ql, qr);

        node.countTotal = (node.left.countTotal + node.right.countTotal) % MOD;
        node.sqTotal = (node.left.sqTotal + node.right.sqTotal) % MOD;
    }

    public int sumCounts(int[] nums) {
        int n = nums.length;
        Node root = new Node();
        java.util.HashMap<Integer, Integer> lastSeen = new java.util.HashMap<>();
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int l = lastSeen.getOrDefault(nums[i], -1) + 1;
            update(0, n - 1, root, l, i);
            lastSeen.put(nums[i], i);
            ans = (ans + root.sqTotal) % MOD;
        }

        return (int) ans;
    }
}