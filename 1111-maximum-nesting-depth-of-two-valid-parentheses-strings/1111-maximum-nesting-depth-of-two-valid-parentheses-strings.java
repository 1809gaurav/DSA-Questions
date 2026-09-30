class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] result = new int[n];
        int depth = 0;

        for (int i = 0; i < n; i++) {
            char c = seq.charAt(i);
            if (c == '(') {
                // Assign group based on current depth, then increment
                result[i] = depth % 2;
                depth++;
            } else {
                // Decrement depth first, then assign group to match its matching '('
                depth--;
                result[i] = depth % 2;
            }
        }

        return result;
    }
}