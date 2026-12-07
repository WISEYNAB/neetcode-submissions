class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        int max = 0;

        for (int i = 0; i < n; i++) {
            int curr = 0;
            int el = nums[i];
            if(map.containsKey(el-1)){
                continue;
            }
            while(map.containsKey(el)) {
                curr++;
                el++;
            }

            max = Math.max(curr, max);
        }

        return max;
    }
}
