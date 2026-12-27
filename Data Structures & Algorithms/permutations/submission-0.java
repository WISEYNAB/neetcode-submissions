class Solution {
    List<List<Integer>> ans;
    int n;
    boolean[] used;
    public List<List<Integer>> permute(int[] nums) {
        n = nums.length;
        ans = new ArrayList<>();
        used = new boolean[n];
        solve(nums,new ArrayList<>());
        return ans;
    }

    void solve(int[] nums,List<Integer> temp){
        if(temp.size() == n){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int j = 0;j < n;j++){
            if(used[j]) continue;

            used[j] = true;
            temp.add(nums[j]);
            solve(nums,temp);
            temp.remove(temp.size() - 1);
            used[j] = false;
        }
        
        return;
    }
}
