class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] post = new int[n];

        pre[0] = nums[0];
        post[n - 1] = nums[n - 1];

        for(int i = 1;i < n;i++){
            pre[i] = nums[i] * pre[i - 1];
        }

        for(int i = n - 2;i >= 0;i--){
            post[i] = nums[i] * post[i+1];
        }

        int[] ans = new int[n];
        for(int i = 0;i < n;i++){
            if(i == 0){
                ans[i] = post[i+1];
            } else if(i == n-1){
                ans[i] = pre[n-2];
            } else {
                ans[i] = pre[i-1] * post[i+1];
            }
        }

        return ans;
    }
}  
