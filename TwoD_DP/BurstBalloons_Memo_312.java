package TwoD_DP;

public class BurstBalloons_Memo_312 {
    //maximum score we can obtain from balloons between i & j
    Integer[][] memo;

    public int maxCoins(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        int arr[] = new int[n+2];
        arr[0] = 1; arr[n+1] = 1;

        for(int i=0;i<n;i++) {
            arr[i+1] = nums[i];
        }
        memo = new Integer[n+2][n+2];

        return solve(0, n+1, arr);
    }

    private int solve(int i, int j, int[] arr) {
        // no balloons in between i & j
        if(j==i+1) return 0;

        if(memo[i][j]!=null) return memo[i][j];

        // the ballon we should burst last
        int max = 0;
        for(int k=i+1;k<j;k++) {
            int coins = 
                solve(i, k, arr) + 
                solve(k, j, arr) + 
                arr[i] * arr[k] * arr[j];
            
            max = Math.max(coins, max);
        }

        return memo[i][j] = max;
    }
}
