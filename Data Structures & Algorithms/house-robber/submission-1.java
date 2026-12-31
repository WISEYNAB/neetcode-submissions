class Solution {
    int n;
    Integer[][] dp;
    public int rob(int[] nums) {
        n = nums.length;
        dp = new Integer[n+1][100000];
        return solve(nums,0,0);
    }

    int solve(int[] nums,int amt,int i){
        if(i >= n){
            return amt;
        }

        if(dp[i][amt] != null) return dp[i][amt];

        return dp[i][amt] = Math.max(solve(nums,amt + nums[i],i+2),solve(nums,amt,i+1));
    }
}
