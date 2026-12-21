class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int best = Integer.MIN_VALUE;

        for (int top = 0; top < rows; top++) {
            int[] sum = new int[cols]; // the shred column
            for (int bottom = top; bottom < rows; bottom++) {
                for (int j = 0; j < cols; j++) {
                    sum[j] += matrix[bottom][j]; // accumulates rows
                }
                // a one‑dimensional task for sum[]
                TreeSet<Integer> seen = new TreeSet<>();
                seen.add(0);
                int preSum = 0;
                for (int num : sum) {
                    preSum += num;
                    Integer floor = seen.ceiling(preSum - k);
                    if (floor != null) {
                        best = Math.max(best, preSum - floor);
                    }
                    seen.add(preSum);
                }
            }
        }
        return best;
    }
}