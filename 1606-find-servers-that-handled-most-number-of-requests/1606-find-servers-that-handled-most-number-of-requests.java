import java.util.*;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        int[] count = new int[k];
        
        // Min-heap storing long[]: {free_time, server_id}
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        
        // TreeSet of available server IDs
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }
        
        for (int i = 0; i < arrival.length; i++) {
            long a = arrival[i];
            long l = load[i];
            
            // 1. Free up servers that finished before or at arrival time `a`
            while (!busy.isEmpty() && busy.peek()[0] <= a) {
                available.add((int) busy.poll()[1]);
            }
            
            // 2. If no servers are available, drop the request
            if (available.isEmpty()) {
                continue;
            }
            
            // 3. Find the first available server >= (i % k)
            int target = i % k;
            Integer assignedServer = available.ceiling(target);
            
            // Wrap around to the start if no server >= target exists
            if (assignedServer == null) {
                assignedServer = available.first();
            }
            
            available.remove(assignedServer);
            
            // 4. Update count and push server to busy heap
            count[assignedServer]++;
            busy.offer(new long[] { a + l, assignedServer });
        }
        
        // Find all servers with the maximum handled requests
        int maxReqs = 0;
        for (int c : count) {
            maxReqs = Math.max(maxReqs, c);
        }
        
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (count[i] == maxReqs) {
                result.add(i);
            }
        }
        
        return result;
    }
}