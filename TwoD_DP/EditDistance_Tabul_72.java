package TwoD_DP;

public class EditDistance_Tabul_72 {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();

        if(m==0) return n;
        if(n==0) return m;

        int[][] dp = new int[m+1][n+1];

        //for empty string to convert to word2
        for(int j=1;j<=n;j++) dp[0][j] = j;

        //for string to convert to empty string
        for(int i=1;i<=m;i++) dp[i][0] = i;

        for(int i=1;i<=m;i++) {
            for(int j=1;j<=n;j++) {
                if(word1.charAt(i-1)==word2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    int in = 1 + dp[i][j-1];
                    int de = 1 + dp[i-1][j];
                    int re = 1 + dp[i-1][j-1];

                    dp[i][j] = Math.min(in, Math.min(de, re));
                }
            }
        }

        return dp[m][n];
    }
}
