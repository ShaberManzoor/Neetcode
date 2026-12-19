package TwoD_DP;

public class DistinctSubseq_Tabul_115 {
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        if(m<n) return 0;
        if(m==n) return s.equals(t) ? 1 : 0;

        // no of ways to make the first j character of t using the first i character of s
        int dp[][] = new int[m+1][n+1];

        // empty subseq of s can form 0 length t
        for(int i=0;i<=m;i++) {
            dp[i][0] = 1;
        }

        for(int i=1;i<=m;i++) {
            for(int j=1;j<=n;j++) {
                if(s.charAt(i-1)==t.charAt(j-1)) {
                    int take = dp[i-1][j-1];
                    int skip = dp[i-1][j];

                    dp[i][j] = take + skip;
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[m][n];
    }
}
