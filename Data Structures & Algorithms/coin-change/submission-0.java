class Solution {
    int n;
    Integer[][] dp;
    public int coinChange(int[] coins, int amount) {
        n = coins.length;
        dp = new Integer[n+1][amount+1];
        int ans = solve(coins,amount,0);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    int solve(int[] coins,int amt,int i){
        if(amt == 0) return 0;
        if(i >= n) return Integer.MAX_VALUE;

        if(dp[i][amt] != null) return dp[i][amt];
       
        
        int take = Integer.MAX_VALUE;
        int skip = Integer.MAX_VALUE;

        if(coins[i] <= amt){
            int res = solve(coins,amt - coins[i],i);

            if(res != Integer.MAX_VALUE){
                take = 1 + res;
            }
        }

        skip = solve(coins,amt,i+1);

        return dp[i][amt] = Math.min(skip,take);
    }
}
