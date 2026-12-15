package TwoD_DP;

public class LCSubseqMemo_1143 {
    //memo[i][j] -> longest common subseq in first i char of string 1 & first j char of string 2
    Integer memo[][];
    
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        memo = new Integer[m][n];

        return solve(text1, m-1, text2, n-1);
    }

    private int solve(String text1, int i, String text2, int j) {
        if(i<0 || j<0) return 0;

        if(memo[i][j]!=null) return memo[i][j];

        int longest = 0;
        if(text1.charAt(i)==text2.charAt(j)) {
            longest = 1 + solve(text1, i-1, text2, j-1);
        } else {
            longest = Math.max(solve(text1, i, text2, j-1), solve(text1, i-1, text2, j));
        }

        return memo[i][j] = longest;
    }
}
