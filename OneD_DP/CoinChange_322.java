package OneD_DP;

public class CoinChange_322 {

    // Tabulation - BOTTOM UP
    public int coinChange(int[] coins, int amount) {
        //minimum coins required to make the amount
        int dp[] = new int[amount+1];

        for(int i=1;i<=amount;i++) {
            if(i%coins[0]==0) {
                dp[i] = i / coins[0];
            } else {
                dp[i] = (int) 1e9;
            }
        }

        for(int i=1;i<coins.length;i++) {
            for(int amt=1;amt<=amount;amt++) {
                int take = coins[i]<=amt ? 1 + dp[amt-coins[i]] : (int) 1e9;
                dp[amt] = Math.min(take, dp[amt]);
            }
        }

        return dp[amount] >= (int) 1e9 ? -1 : dp[amount];
    }

    // Memoizaiton (TOP DOWN)
    Integer[][] dp;
    public int coinChangeMemo(int[] coins, int amount) {
        int n = coins.length;

        // no. of ways to make the amount using the coins till index i
        dp = new Integer[n][amount+1];

        int ans = solve(coins, n-1, amount);

        return ans >= (int) 1e9 ? -1 : ans;
    }

    public int solve(int[] coins, int ind, int amount) {
        if(amount==0) return 0;

        if(ind==0) {
            if(amount%coins[0]==0) return amount/coins[0];
            return (int) 1e9;
        }

        if(dp[ind][amount]!=null) return dp[ind][amount];

        int notTake = solve(coins, ind-1, amount);
        int take = coins[ind]<=amount ? 1 + solve(coins, ind, amount-coins[ind]) : (int) 1e9;

        return dp[ind][amount] = Math.min(notTake, take);
    }
}
