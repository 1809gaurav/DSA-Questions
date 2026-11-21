import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            adj.get(parent[i]).add(i);
        }

        int[] newParent = new int[n];
        Arrays.fill(newParent, -1);
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        dfsReparent(0, parent, s, adj, newParent, lastSeen);

        List<List<Integer>> newAdj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            newAdj.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            newAdj.get(newParent[i]).add(i);
        }

        int[] ans = new int[n];
        dfsSize(0, newAdj, ans);
        return ans;
    }

    private void dfsReparent(
            int u,
            int[] parent,
            String s,
            List<List<Integer>> adj,
            int[] newParent,
            int[] lastSeen) {
        int c = s.charAt(u) - 'a';
        if (u > 0) {
            newParent[u] = (lastSeen[c] != -1) ? lastSeen[c] : parent[u];
        }

        int prev = lastSeen[c];
        lastSeen[c] = u;
        for (int v : adj.get(u)) {
            dfsReparent(v, parent, s, adj, newParent, lastSeen);
        }
        lastSeen[c] = prev;
    }

    private int dfsSize(int u, List<List<Integer>> newAdj, int[] ans) {
        int size = 1;
        for (int v : newAdj.get(u)) {
            size += dfsSize(v, newAdj, ans);
        }
        ans[u] = size;
        return size;
    }
}