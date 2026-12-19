package TwoD_DP;

public class LongestIncreasingPath_329 {
    int[][] dir = {
        {-1, 0}, // UP
        {0, 1}, // RIGHT
        {1, 0}, // DOWN
        {0, -1} // LEFT
    };
    int[][] memo;

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        memo = new int[m][n];
        int ans = 0;

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(memo[i][j]==0) {
                    ans = Math.max(ans, solve(matrix, i, j));
                }
            }
        }

        return ans;
    }

    public int solve(int[][] matrix, int r, int c) {
        if(memo[r][c]!=0) return memo[r][c];

        int ans = 1;

        for(int d[]: dir) {
            int nr = r + d[0];
            int nc = c + d[1];

            if(nr<0 || nr>=matrix.length || nc<0 || nc>=matrix[0].length || matrix[nr][nc]<=matrix[r][c]) continue;

            ans = Math.max(ans, 1 + solve(matrix, nr, nc));
        }

        return memo[r][c] = ans;
    }
}
