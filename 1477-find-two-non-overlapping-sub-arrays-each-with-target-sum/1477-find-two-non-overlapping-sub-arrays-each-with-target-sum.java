class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        // minLen[i] stores the minimum length of a target sub-array ending at or before index i
        int[] minLen = new int[n];
        
        // Initialize minLen array with a large value
        int INF = 1_000_000;
        for (int i = 0; i < n; i++) {
            minLen[i] = INF;
        }

        int currentSum = 0;
        int left = 0;
        int minTotalLength = INF;
        int currentMinLen = INF;

        for (int right = 0; right < n; right++) {
            currentSum += arr[right];

            // Shrink window if currentSum exceeds target
            while (currentSum > target) {
                currentSum -= arr[left];
                left++;
            }

            // If a valid sub-array ending at 'right' is found
            if (currentSum == target) {
                int len = right - left + 1;

                // Check if a valid sub-array exists strictly to the left of current window
                if (left > 0 && minLen[left - 1] != INF) {
                    minTotalLength = Math.min(minTotalLength, len + minLen[left - 1]);
                }

                currentMinLen = Math.min(currentMinLen, len);
            }

            // Update minLen for current index 'right'
            if (right > 0) {
                minLen[right] = Math.min(minLen[right - 1], currentMinLen);
            } else {
                minLen[right] = currentMinLen;
            }
        }

        return minTotalLength >= INF ? -1 : minTotalLength;
    }
}