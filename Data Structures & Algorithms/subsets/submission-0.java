class Solution {
    List<List<Integer>> ans;
    int n;
    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        n = nums.length;
        solve(0,new ArrayList<>(),nums);
        return ans;
    }

    void solve(int i,List<Integer> temp,int[] nums){
        if(i >= n){
            ans.add(new ArrayList<>(temp));
            return;
        }

        solve(i+1,temp,nums);
        temp.add(nums[i]);
        solve(i+1,temp,nums);
        temp.remove(temp.size() - 1);
    }
}
