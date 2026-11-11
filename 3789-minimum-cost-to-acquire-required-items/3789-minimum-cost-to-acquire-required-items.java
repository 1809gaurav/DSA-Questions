class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long minNeed = Math.min(need1, need2);
        long maxNeed = Math.max(need1, need2);
        
        long minTotalCost = Long.MAX_VALUE;
        
        // Evaluate cost at i = 0
        minTotalCost = Math.min(minTotalCost, 0L * costBoth + (long) Math.max(0, need1 - 0) * cost1 + (long) Math.max(0, need2 - 0) * cost2);
        
        // Evaluate cost at i = minNeed
        minTotalCost = Math.min(minTotalCost, minNeed * costBoth + (long) Math.max(0, need1 - minNeed) * cost1 + (long) Math.max(0, need2 - minNeed) * cost2);
        
        // Evaluate cost at i = maxNeed
        minTotalCost = Math.min(minTotalCost, maxNeed * costBoth + (long) Math.max(0, need1 - maxNeed) * cost1 + (long) Math.max(0, need2 - maxNeed) * cost2);
        
        return minTotalCost;
    }
}