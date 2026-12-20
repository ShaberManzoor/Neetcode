package TwoD_DP;

public class BurstBalloons_Tabul_312 {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        int arr[] = new int[n+2];
        arr[0] = arr[n+1] = 1;

        for(int i=0;i<n;i++) {
            arr[i+1] = nums[i];
        }

        // max coins earn by busting the balloons btw i & j
        int dp[][] = new int[n+2][n+2];

        for(int len=2;len<n+2;len++) {
            for(int i=0;i+len<n+2;i++) {
                int j = i+len;
                int max = 0;
                for(int k=i+1;k<len;k++) {
                    int coins = dp[i][k] + dp[k][j] + arr[i] * arr[k] * arr[j];
                    max = Math.max(max, coins);
                }

                dp[i][j] = max;
            }
        }

        return dp[0][n+1];
    }
}
