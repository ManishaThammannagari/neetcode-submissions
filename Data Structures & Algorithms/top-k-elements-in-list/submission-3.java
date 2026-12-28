class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int res[]=new int[k];
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(!hm.containsKey(nums[i])){
                hm.put(nums[i],1);
            }else{
                hm.put(nums[i],hm.get(nums[i])+1);
            }
        }
        Map<Integer, Integer> byValueDesc = hm.entrySet().stream()
    .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
        (a, b) -> a, LinkedHashMap::new)); 

    
        for (Integer key : byValueDesc.keySet()) {

            if (j == k) {
                break;
            }

            res[j++] = key;
        }

        return res;
    
       
     
    }
}
