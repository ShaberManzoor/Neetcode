package TwoD_DP;

public class EditDistance_Memo_72 {
    // Minimum operation to convert i characters of word1 to j characters of word2
    Integer memo[][];

    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        
        memo = new Integer[m+1][n+1];

        return solve(word1, m, word2, n);
    }

    private int solve(String w1, int i, String w2, int j) {
        if(i==0) return j;
        if(j==0) return i;

        if(memo[i][j]!=null) return memo[i][j];

        if(w1.charAt(i-1)==w2.charAt(j-1)) return memo[i][j] = solve(w1, i-1, w2, j-1);

        int in = 1 + solve(w1, i, w2, j-1);
        int del = 1 + solve(w1, i-1, w2, j);
        int re = 1 + solve(w1, i-1, w2, j-1);

        return memo[i][j] = Math.min(del, Math.min(in, re));
    }
}
