package OneD_DP;

import java.util.Arrays;

public class HouseRobber_198 {

    // Bottom Up Approach
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        int[] dp = new int[n+1];
        dp[1] = nums[0];
        
        for(int i=2;i<=n;i++) {
            int rob = nums[i-1] + dp[i-2];
            int dontRob = dp[i-1];
            dp[i] = Math.max(rob, dontRob);
        }

        return dp[n];
    }

    //TOP DOWN 
    public int robMemo(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        int[] memo = new int[n];
        Arrays.fill(memo,-1);

        return solve(nums, n-1, memo);
    }

    public int solve(int[] nums, int i, int[] memo) {
        if(i<0) return 0;
        if(i==0) return memo[0] = nums[0];

        if(memo[i]!=-1) return memo[i];

        //rob current house
        int rob = nums[i] + solve(nums, i-2, memo);
        int dontRob = solve(nums, i-1, memo);

        return memo[i] = Math.max(rob, dontRob);
    }
}
