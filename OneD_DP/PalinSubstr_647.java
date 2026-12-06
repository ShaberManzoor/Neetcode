package OneD_DP;

public class PalinSubstr_647 {
    public int countSubstrings(String s) {
        int n = s.length();
        if(n==1) return 1;

        // dp[i][j] -> substring from i to j is palindrome or not
        boolean dp[][] = new boolean[n][n];
        int substrings = n;

        //substrings of length 1
        for(int i=0;i<n;i++) {
            dp[i][i] = true;
        }

        //substrings of length 2 to n
        for(int len=2;len<=n;len++) {
            for(int i=0;i<=n-len;i++) {
                int j = i + len - 1;

                if(s.charAt(i)==s.charAt(j)) {
                    if(len==2 || dp[i+1][j-1]) {
                        dp[i][j] = true;
                        substrings++;
                    }
                }
            }
        }

        return substrings;
    }
}
