
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[][] dp = new int[m][n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        return countMaze(obstacleGrid, 0, 0, m, n, dp);
    }

    static int countMaze(int[][] obstacleGrid, int row, int col,
                         int m, int n, int[][] dp) {

        if(row >= m || col >= n || obstacleGrid[row][col] == 1) {
            return 0;
        }

        if(row == m - 1 && col == n - 1) {
            return 1;
        }

        if(dp[row][col] != -1) {
            return dp[row][col];
        }

        int down = countMaze(obstacleGrid, row + 1, col, m, n, dp);
        int right = countMaze(obstacleGrid, row, col + 1, m, n, dp);

        return dp[row][col] = down + right;
    }
}
