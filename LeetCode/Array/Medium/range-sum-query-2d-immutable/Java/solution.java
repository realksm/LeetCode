class NumMatrix {
    private int[][] prefix;
    public NumMatrix(int[][] matrix) {
        if (matrix.length == 0) return;

        int m = matrix.length;
        int n = matrix[0].length;
        prefix = new int[m + 1][n + 1];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                prefix[i + 1][j + 1] = matrix[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return prefix[row2 + 1][col2 + 1] - prefix[row1][col2 + 1] - prefix[row2 + 1][col1] + prefix[row1][col1];
    }

    /* 0, 0, 1, 1 -> p[2][2] - p[0][2] - p[2][0] + p[0][0] = 10 - 0 - 0 + 0 = 10;
    1 2 
    3 4

    0 0 0 
    0 1 3
    0 4 10
    */
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */
