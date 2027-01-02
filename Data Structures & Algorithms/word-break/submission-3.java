class Solution {
    int n;
    Set<String> set;
    Boolean[] dp;
    public boolean wordBreak(String s, List<String> wordDict) {
        set = new HashSet<>();
        n = s.length();
        dp = new Boolean[n+1];
        for(int i = 0;i < wordDict.size();i++){
            set.add(wordDict.get(i));
        }
        return solve(0,s);
    }

    boolean solve(int i,String s){
        if(i == n) return true;

        if(set.contains(s.substring(i))) return true;

        if(dp[i] != null) return dp[i];
        for(int j = i+1;j <= n;j++){
            String temp = s.substring(i,j);

            if(set.contains(temp) && solve(j,s)){
                return dp[i] = true;
            }
        }

        return dp[i] = false;
    }
}
