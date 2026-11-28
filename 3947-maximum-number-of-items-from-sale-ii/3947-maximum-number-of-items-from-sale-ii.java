import java.util.Map;
import java.util.TreeMap;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count items per factor, then accumulate counts of multiples
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // multiplesCount[f] = number of items whose factor is a multiple of f
        int[] multiplesCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            for (int multiple = f; multiple <= maxFactor; multiple += f) {
                multiplesCount[f] += freq[multiple];
            }
        }

        // Collect profitable (+2 item) opportunities sorted by price ascending
        // Only worth taking if cost <= 2 * minPrice
        TreeMap<Long, Long> bonusDealsByPrice = new TreeMap<>();
        long maxBonusPrice = 2L * minPrice;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            long gain = multiplesCount[factor] - 1L; // exclude self (i != j)

            if (gain > 0 && price <= maxBonusPrice) {
                bonusDealsByPrice.put(price, bonusDealsByPrice.getOrDefault(price, 0L) + gain);
            }
        }

        long remainingBudget = budget;
        long totalItems = 0;

        // Greedily buy cheapest +2 deals first
        for (Map.Entry<Long, Long> entry : bonusDealsByPrice.entrySet()) {
            long price = entry.getKey();
            long availableDeals = entry.getValue();

            long take = Math.min(availableDeals, remainingBudget / price);
            totalItems += take * 2L;
            remainingBudget -= take * price;
        }

        // Spend remaining budget on the cheapest item overall (+1 item each)
        totalItems += remainingBudget / minPrice;

        return (int) totalItems;
    }
}
