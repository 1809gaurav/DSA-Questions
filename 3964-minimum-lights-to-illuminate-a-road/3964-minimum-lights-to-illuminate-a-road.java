class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] lit = new boolean[n];
        int activeBulbs = 0;
        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];
            lit[i] = activeBulbs > 0;
        }

        int additional = 0;
        int i = 0;
        while (i < n) {
            if (!lit[i]) {
                additional++;
                i += 3;
            } else {
                i++;
            }
        }

        return additional;
    }
}