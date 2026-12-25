class Solution {
    public long maxMatrixSum(int[][] matrix) {
        long sum = 0;
        int min = Integer.MAX_VALUE;
        int count = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                int num = matrix[i][j];
                if (num < 0) {
                    count++;
                }
                sum += Math.abs(num);
                min = Math.min(min, Math.abs(num));
            }
        }
        if (count % 2 != 0) {
            sum -= 2L * min;
        }
        return sum;
    }
}