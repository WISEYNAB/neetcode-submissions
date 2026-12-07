class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0) + 1);
        }

        for(int i : map.keySet()){
            int count = map.get(i);
            pq.add(new int[]{i,count});

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] ans = new int[k];

        for(int i = 0;i < k;i++){
            ans[i] = pq.poll()[0];
        }

        return ans;
    }
}
