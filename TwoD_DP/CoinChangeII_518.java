package TwoD_DP;

public class CoinChangeII_518 {
    //memo[amt][i] -> no. of ways to make the amt using the coins till the ith index
    Integer memo[][];
    public int change(int amount, int[] coins) {
        int n = coins.length;
        if(n==1 && (amount%coins[0]==0)) return 1;

        memo = new Integer[amount+1][n];

        return solve(amount, coins, n-1);
    }

    private int solve(int amt, int[] coins, int ind) {
        if(amt==0) return 1;

        if(ind==0) {
            return amt%coins[0]==0 ? 1 : 0;
        }

        if(amt<0) return 0;

        if(memo[amt][ind]!=null) return memo[amt][ind];

        int take = solve(amt-coins[ind], coins, ind);
        int skip = solve(amt, coins, ind-1);

        return memo[amt][ind] = take + skip;
    }
}
