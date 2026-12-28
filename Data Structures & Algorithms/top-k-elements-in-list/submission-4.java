class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
         int res[]=new int[k];
         int l=0;
        for(int i=0;i<nums.length;i++){
            if(!hm.containsKey(nums[i])){
                hm.put(nums[i],1);
            }else{
                hm.put(nums[i],hm.get(nums[i])+1);
            }
        }
        PriorityQueue<Map.Entry<Integer,Integer>> pq=new PriorityQueue<>(Map.Entry.comparingByValue());
       for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {

    pq.offer(entry);

    if (pq.size() > k) {
       pq.poll();
    }
}
  //int l = 0;

        while (!pq.isEmpty()) {
            res[l++] = pq.poll().getKey();
        }

        return res;
       

        
    }
}
