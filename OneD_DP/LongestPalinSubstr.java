package OneD_DP;

public class LongestPalinSubstr {
    public String longestPalindrome(String s) {
        int n = s.length();
        if(n==1) return s;

        boolean[][] dp = new boolean[n][n]; //dp[i][j] -> substring from i to is palindrome or not

        //substring of length 1
        for(int i=0;i<n;i++) dp[i][i] = true;

        int st = 0;
        int maxLen = 1;

        //substring of length 2 to n
        for(int len=2;len<=n;len++) {
            for(int i=0;i<=n-len;i++) {
                int j = i + len - 1;

                if(s.charAt(i)==s.charAt(j)) {
                    if(len==2 || dp[i+1][j-1]) {
                        dp[i][j] = true;
                        if(len>maxLen) {
                            st = i;
                            maxLen = len;
                        }
                    }
                }
            }
        }

        return s.substring(st, st+maxLen);
    }

    class OptimisedSoln {
        int st = 0;
        int maxLen = 1;

        public String longestPalindrome(String s) {
            int n = s.length();
            if(n==1) return s;

            for(int i=0;i<n;i++) {
                // odd substring with center i
                expand(i, i, s);
                
                //even substring with centers i & i+1
                expand(i, i+1, s);
            }

            return s.substring(st, st+maxLen);
        }

        private void expand(int left, int right, String s) {
            while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)) {
                left--;
                right++;
            }

            int len = right - left - 1;
            if(len>maxLen) {
                st = left+1;
                maxLen = len;
            }
        }
    }
}
