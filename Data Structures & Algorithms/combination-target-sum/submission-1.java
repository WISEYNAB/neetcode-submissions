class Solution {
    List<List<Integer>> ans;
    int n;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        n = nums.length;
        ans = new ArrayList<>();
        solve(nums,0,new ArrayList<>(),target);
        return ans;
    }

    void solve(int[] nums,int ind,List<Integer> temp,int sum){
        if(sum == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i = ind;i < n;i++){
            if(nums[i] > sum) continue;
            temp.add(nums[i]);
            solve(nums,i,temp,sum - nums[i]);
            temp.remove(temp.size() - 1);
        }

        return;
    }
}
