package TwoD_DP;

public class UniquePaths_Memo_62 {
    public int uniquePaths(int m, int n) {
        if(m==1 || n==1) return 1;

        //dp[i][j] -> No. of ways to reach the cell (i, j)
        Integer[][] dp = new Integer[m][n];
        return solve(m-1, n-1, dp);
    }

    private int solve(int ri, int ci, Integer[][] dp) {
        if(ri==0 || ci==0) return 1;

        if(dp[ri][ci]!=null) return dp[ri][ci];

        // no. of ways to reach the cell (ri, ci) from the above cell
        int up = solve(ri-1, ci, dp);

        // no. of ways to reach the cell (ri, ci) from the left cell
        int left = solve(ri, ci-1, dp);

        return dp[ri][ci] = up + left;
    }
}
