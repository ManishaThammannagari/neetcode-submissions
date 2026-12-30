class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> ts=new TreeSet<>();
        int max=Integer.MIN_VALUE;
        int c=0;
        for(int i=0;i<nums.length;i++){
            ts.add(nums[i]);
        }
        if(ts.size()==0){
            return 0;
        }
        Integer previous=null;
        for(Integer current:ts){
            if(previous==null){
                c=1;
            }
            else if((current - previous)==1){
                    c++;
            }else{
              c=1;
            }
            if(max<c){
                max=c;
            }
            previous=current;
        }
        return max;

    }
}
