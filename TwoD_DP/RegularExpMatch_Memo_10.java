package TwoD_DP;

public class RegularExpMatch_Memo_10 {
    // is it possible to make the first i char of s with j char of p
    Boolean memo[][];

    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();

        memo = new Boolean[m+1][n+1];

        return solve(0, s, 0, p);
    }

    private boolean solve(int i, String s, int j, String p) {
        //no character remains in p
        if(j==p.length()) {
            return i==s.length();
        }

        if(memo[i][j]!=null) return memo[i][j];

        // the character matches
        boolean match = 
            i<s.length() && (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.');

        boolean ans;
        if(j+1<p.length() && p.charAt(j+1)=='*') {
            // zero or one occurence
            ans = solve(i, s, j+2, p) || (match && solve(i+1, s, j, p));
        } else {
            ans = match && solve(i+1, s, j+1, p);
        }

        return memo[i][j] = ans;
    }
}
