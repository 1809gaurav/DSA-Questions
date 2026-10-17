import java.util.Arrays;

class Solution {
    // Helper method to compute the sum of digits of a number
    private int getDigitSum(int x) {
        int sum = 0;
        while (x > 0) {
            sum += x % 10;
            x /= 10;
        }
        return sum;
    }

    public int minSwaps(int[] nums) {
        int n = nums.length;

        // Custom class to hold the value, its digit sum, and its original index
        class Element implements Comparable<Element> {
            int val;
            int digitSum;
            int origIdx;

            Element(int val, int origIdx) {
                this.val = val;
                this.digitSum = getDigitSum(val);
                this.origIdx = origIdx;
            }

            @Override
            public int compareTo(Element other) {
                if (this.digitSum != other.digitSum) {
                    return Integer.compare(this.digitSum, other.digitSum);
                }
                return Integer.compare(this.val, other.val);
            }
        }

        Element[] elements = new Element[n];
        for (int i = 0; i < n; i++) {
            elements[i] = new Element(nums[i], i);
        }

        // Sort based on digit sum, then by value
        Arrays.sort(elements);

        // Track visited elements for cycle decomposition
        boolean[] visited = new boolean[n];
        int swaps = 0;

        for (int i = 0; i < n; i++) {
            // If already visited or already in the correct sorted position
            if (visited[i] || elements[i].origIdx == i) {
                continue;
            }

            // Traverse the cycle
            int cycleSize = 0;
            int curr = i;

            while (!visited[curr]) {
                visited[curr] = true;
                curr = elements[curr].origIdx;
                cycleSize++;
            }

            if (cycleSize > 1) {
                swaps += (cycleSize - 1);
            }
        }

        return swaps;
    }
}