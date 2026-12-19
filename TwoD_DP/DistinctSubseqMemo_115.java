package TwoD_DP;

public class DistinctSubseqMemo_115 {
    // no. of ways to make the t[0..j] from s[0..i]
    Integer memo[][];
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        if(m<n) return 0;
        if(m==n) return s.equals(t) ? 1 : 0;

        memo = new Integer[m][n];

        return solve(s, m-1, t, n-1);
    }

    public int solve(String s, int i, String t, int j) {
        // no char remains in t
        if(j<0) return 1;

        //no char remains in s
        if(i<0) return 0;

        if(memo[i][j]!=null) return memo[i][j];

        if(s.charAt(i)==t.charAt(j)) {
            int take = solve(s, i-1, t, j-1);
            int skip = solve(s, i-1, t, j);

            return memo[i][j] = take + skip;
        }

        return memo[i][j] = solve(s, i-1, t, j);
    }
}
