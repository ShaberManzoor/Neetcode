package OneD_DP;

public class MinCostClimbingStairs_746 {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n+1]; //minimum cost to the step i
        dp[0] = dp[1] = 0;
        
        for(int i=2;i<=n;i++) {
            int oneStepBack = cost[i-1] + dp[i-1];
            int twoStepBack = cost[i-2] + dp[i-2];

            dp[i] = Math.min(oneStepBack, twoStepBack);
        }

        return dp[n];
    }
}
