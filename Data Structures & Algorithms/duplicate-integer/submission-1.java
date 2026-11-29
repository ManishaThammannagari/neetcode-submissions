class Solution {
    public boolean hasDuplicate(int[] nums) {

        //Using HashSet rather than using HashMap which maked extra effor to store key value pairs.

        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!hs.add(nums[i])){
                return true;
            }
        }
     return false;     
    }
}