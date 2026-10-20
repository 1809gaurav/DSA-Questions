import java.util.*;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);

        // Find all divisors of n
        List<Integer> divisors = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                divisors.add(i);
                if (i * i != n) {
                    divisors.add(n / i);
                }
            }
        }

        long totalSum = 0;

        for (int k : divisors) {
            if (isSortable(nums, sortedNums, n, k)) {
                totalSum += k;
            }
        }

        return (int) totalSum;
    }

    private boolean isSortable(int[] nums, int[] sortedNums, int n, int k) {
        for (int i = 0; i < n; i += k) {
            int L = i;
            int R = i + k - 1;

            int drops = 0;
            int dropIdx = -1;
            for (int j = L; j < R; j++) {
                if (nums[j] > nums[j + 1]) {
                    drops++;
                    dropIdx = j;
                }
            }

            if (drops > 1) {
                return false;
            }

            if (drops == 0) {
                for (int j = L; j <= R; j++) {
                    if (nums[j] != sortedNums[j]) return false;
                }
            } else {
                int rotatedIdx = dropIdx + 1;
                for (int j = 0; j < k; j++) {
                    int currVal = nums[L + (rotatedIdx - L + j) % k];
                    if (currVal != sortedNums[L + j]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}