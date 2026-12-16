package TwoD_DP;

public class BuySellStockCooldown_309 {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if(n==1) return 0;

        // dp[i][0] -> maximum profit you can earn till ith day if you cannt buy the ith stock
        // dp[i][1] -> maximum profit you can earn till ith day if you can buy the ith stock
        Integer memo[][] = new Integer[n][2];

        return solve(prices, memo, 0, 1);
    }

    public int solve(int[] prices, Integer[][] memo, int day, int canBuy) {
        if(day>=prices.length) return 0;

        if(memo[day][canBuy]!=null) return memo[day][canBuy];

        if(canBuy==1) {
            int buy = -prices[day] + solve(prices, memo, day+1, 0);
            int dontBuy = solve(prices, memo, day+1, 1);

            return memo[day][canBuy] = Math.max(buy, dontBuy);
        } 

        int sell = prices[day] + solve(prices, memo, day+2, 1);
        int dontSell = solve(prices, memo, day+1, 0);

        return memo[day][canBuy] = Math.max(sell, dontSell);
    }
}
