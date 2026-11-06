import java.util.Arrays;

class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        int m = logs.length;
        int qLen = queries.length;
        
        // Sort logs by timestamp
        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));
        
        // Create an array of queries with their original indices so we can reorder them
        int[][] indexedQueries = new int[qLen][2];
        for (int i = 0; i < qLen; i++) {
            indexedQueries[i][0] = i;         // original index
            indexedQueries[i][1] = queries[i]; // query time
        }
        
        // Sort queries by time
        Arrays.sort(indexedQueries, (a, b) -> Integer.compare(a[1], b[1]));
        
        int[] res = new int[qLen];
        int[] serverCount = new int[n + 1]; // Server IDs are 1-indexed up to n
        int uniqueServers = 0;
        
        int l = 0;
        int r = 0;
        
        for (int i = 0; i < qLen; i++) {
            int originalIdx = indexedQueries[i][0];
            int qTime = indexedQueries[i][1];
            
            int windowStart = qTime - x;
            int windowEnd = qTime;
            
            // Expand the right pointer to include logs up to qTime
            while (r < m && logs[r][1] <= windowEnd) {
                int serverId = logs[r][0];
                if (serverCount[serverId] == 0) {
                    uniqueServers++;
                }
                serverCount[serverId]++;
                r++;
            }
            
            // Contract the left pointer to remove logs older than windowStart
            while (l < r && logs[l][1] < windowStart) {
                int serverId = logs[l][0];
                serverCount[serverId]--;
                if (serverCount[serverId] == 0) {
                    uniqueServers--;
                }
                l++;
            }
            
            // Total servers minus servers that received requests in the window
            res[originalIdx] = n - uniqueServers;
        }
        
        return res;
    }
}